"""Writes types.ts, params.ts and resources.ts for the JavaScript/TypeScript package."""
import re
from pathlib import Path

from model import pascal

HEADER = "// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.\n"


def camel(name):
    p = pascal(name)
    return p[:1].lower() + p[1:]


def doc(text, indent=""):
    return f"{indent}/** {text.replace('*/', '* /')} */"


def ts_type(t):
    base = {"string": "string", "integer": "number", "int32": "number", "number": "number", "boolean": "boolean",
            "any": "unknown", "file": "FileInput"}.get(t.kind)
    if t.kind == "ref":
        base = t.name
    if t.kind == "cost":
        base = f"number | {t.name}"
    if t.kind == "array":
        inner = ts_type(t.item)
        base = f"({inner})[]" if "|" in inner else f"{inner}[]"
        if t.item.kind == "file":
            base = f"{inner} | {base}"
    return f"{base} | null" if t.nullable and base != "unknown" else base


def prop(f, indent="  "):
    lines = [doc(f.doc, indent)] if f.doc else []
    return lines + [f"{indent}{f.name}{'' if f.required else '?'}: {ts_type(f.type)};"]


def write_types(api):
    out = [HEADER]
    for s in sorted(api.schemas.values(), key=lambda s: s.name):
        if s.doc:
            out.append(doc(s.doc))
        out.append(f"export interface {s.name} {{")
        for f in s.fields:
            f.name = f.api
            out += prop(f)
        out.append("}\n")
    return "\n".join(out)


def names_in(text, api):
    return sorted(set(re.findall(r"\b[A-Z]\w+\b", text)) & set(api.schemas))


def plan(m, r):
    """Which values are plain arguments, and which go in the options object."""
    fields = [f for f in m.fields]
    required = [f for f in fields if f.required]
    direct = required if len(required) == 1 and not m.has_body else []
    rest = [f for f in fields if f not in direct]
    params = f"{r.class_name}{pascal(m.name)}Params" if rest or m.dynamic else None
    return direct, rest, params


def write_method(m, r, params_out):
    direct, rest, params = plan(m, r)
    if params:
        params_out.append(f"/** Values for `{'.'.join(camel(p) for p in r.path + (m.name,))}`. */")
        params_out.append(f"export interface {params} {{")
        for f in rest:
            params_out.extend(prop(f))
        if m.dynamic:
            params_out += [doc("Custom field values, keyed by custom field ID.", "  "), "  custom_fields?: Record<number, unknown>;"]
        params_out.append("}\n")
    returns = "DownloadedFile" if m.binary else f"Page<{ts_type(m.page_item)}>" if m.page_item else ts_type(m.returns)
    options = "CreateOptions" if m.retry == "safe_with_idempotency_key" else "RequestOptions"
    optional = not any(f.required for f in rest)
    args = [f"{camel(f.name)}: {ts_type(f.type)}" for f in direct]
    if params:
        args.append(f"params: {params}{' = {}' if optional else ''}")
    args.append(f"options?: {options}")
    out = ["  /**", f"   * {m.summary.replace('*/', '* /')}."]
    out += [f"   * @param {camel(f.name)} {f.doc}" for f in direct if f.doc]
    out += [f"   * @see {m.url}", "   */", f"  {camel(m.name)}({', '.join(args)}): Promise<{returns}> {{"]
    call = [f'retry: "{m.retry}"']
    where = "form" if m.multipart else "body" if m.has_body else "query"
    if m.has_body:
        if m.dynamic:
            out.append("    const { custom_fields, ...values } = params;")
            call.append("body: { ...values, ...Object.fromEntries(Object.entries(custom_fields ?? {}).map(([id, value]) => [`custom_${id}`, value])) }")
        else:
            call.append(f"{where}: {'params' if params else '{}'}")
    else:
        fields = [f'"{f.api}": {camel(f.name)}' for f in direct]
        special = [f for f in rest if f.api != f.name]
        if special:
            out.append(f"    const {{ {', '.join(f.name for f in special)}, ...filters }} = params;")
            fields += ["...filters"] + [f'"{f.api}": {f.name}' for f in special]
        elif params:
            fields.append("...params")
        fields += [f'"{k}": true' for k in m.fixed]
        if fields:
            call.append(f"query: {{ {', '.join(fields)} }}")
    if m.binary:
        call.append("binary: true")
    call.append("options")
    out += [f'    return this.transport.request("{m.verb}", "{m.path}", {{ {", ".join(call)} }});', "  }"]
    if m.paged:
        name = {"list": "listAll", "list_lites": "listAllLites", "search": "searchAll"}[m.name]
        kept = [f for f in rest if f.name not in ("limit", "offset")]
        all_params = f'Omit<{params}, "limit" | "offset"> & {{ pageSize?: number }}'
        optional = not any(f.required for f in kept)
        args = [f"{camel(f.name)}: {ts_type(f.type)}" for f in direct] + [f"params: {all_params}{' = {}' if optional else ''}", "options?: RequestOptions"]
        passed = ", ".join([camel(f.name) for f in direct] + ["{ ...filters, limit: pageSize, offset }", "options"])
        cast = f" as {params}" if not optional else ""
        if cast:
            passed = passed.replace("offset }", "offset }" + cast)
        out += ["", "  /**", f"   * {m.summary}. Reads every page for you, one page (`pageSize`, default 100) at a time as you loop.",
                f"   * @see {m.url}", "   */",
                f"  {name}({', '.join(args)}): AsyncGenerator<{ts_type(m.page_item)}, void, undefined> {{",
                "    const { pageSize = 100, ...filters } = params;",
                f"    return pages((offset) => this.{camel(m.name)}({passed}));", "  }"]
    return out


def write(api, folder):
    target = Path(folder) / "src"
    params, body = [], []
    for r in sorted(api.resources(), key=lambda r: -len(r.path)) + [api.root]:
        name = f"{r.class_name}Resource" if r.path else "RootResource"
        body.append(f"export class {name} {{")
        body += [f"  readonly {camel(k)}: {c.class_name}Resource;" for k, c in r.children.items()]
        body.append("  /** @internal */\n  protected readonly transport: Transport;\n")
        body += ["  constructor(transport: Transport) {", '    Object.defineProperty(this, "transport", { value: transport, enumerable: false });', "    this.transport = transport;"]
        body[-2:] = ["    this.transport = transport;"]
        body += [f"    this.{camel(k)} = new {c.class_name}Resource(transport);" for k, c in r.children.items()]
        body.append("  }")
        for m in r.methods:
            body += [""] + write_method(m, r, params)
        body.append("}\n")
    params_text, body_text = "\n".join(params), "\n".join(body)
    types_text = write_types(api)
    imports = lambda text: f'import type {{ {", ".join(names_in(text, api))} }} from "./types.js";\n'
    params_text = HEADER + 'import type { FileInput } from "./core.js";\n' + imports(params_text) + "\n" + params_text
    used = sorted(set(re.findall(r"\b\w+Params\b", body_text)))
    body_text = (HEADER + 'import { pages, type CreateOptions, type DownloadedFile, type Page, type RequestOptions, type Transport } from "./core.js";\n'
                 + f'import type {{ {", ".join(used)} }} from "./params.js";\n' + imports(body_text) + "\n" + body_text)
    for file, text in (("types.ts", types_text), ("params.ts", params_text), ("resources.ts", body_text)):
        (target / file).write_text(text.rstrip() + "\n", encoding="utf-8", newline="\n")
