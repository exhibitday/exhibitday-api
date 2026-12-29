"""Writes the models, requests and resources of the Java package."""
from pathlib import Path

from model import pascal

HEADER = "// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.\n"
KEYWORDS = {"abstract", "class", "default", "import", "interface", "new", "package", "private", "public", "return", "switch", "this", "void", "for", "case"}


def camel(name):
    p = pascal(name)
    text = p[:1].lower() + p[1:]
    return text + "Value" if text in KEYWORDS else text


def clean(text):
    return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("*/", "* /").replace("@", "&#64;").replace("\\u", "\\ u")


def doc(text, indent):
    return f"{indent}/** {clean(text)} */"


def model_type(t):
    base = {"string": "String", "integer": "Long", "int32": "Integer", "number": "BigDecimal", "boolean": "Boolean", "any": "JsonNode"}.get(t.kind)
    return base or (t.name if t.kind == "ref" else f"List<{model_type(t.item)}>")


def input_types(t):
    """The types a setter accepts, widest use first."""
    if t.kind == "string":
        return ["String", "LocalDate"] if t.date else ["String"]
    if t.kind == "cost":
        return [t.name, "BigDecimal"]
    if t.kind == "array" and t.item.kind == "file":
        return ["FileUpload", "List<FileUpload>"]
    if t.kind == "array":
        return [f"List<{input_types(t.item)[0]}>"]
    return [{"integer": "Long", "int32": "Long", "number": "BigDecimal", "boolean": "Boolean", "any": "Object", "file": "FileUpload"}.get(t.kind) or t.name]


IMPORTS = {"List<": "java.util.List", "Map<": "java.util.Map", "LinkedHashMap<": "java.util.LinkedHashMap", "BigDecimal": "java.math.BigDecimal",
           "LocalDate": "java.time.LocalDate", "JsonNode": "com.fasterxml.jackson.databind.JsonNode", "JsonProperty(": "com.fasterxml.jackson.annotation.JsonProperty",
           "JsonAnySetter": "com.fasterxml.jackson.annotation.JsonAnySetter", "FileUpload": "com.exhibitday.FileUpload", "RequestValues": "com.exhibitday.RequestValues",
           "Transport": "com.exhibitday.Transport", "Call(": "com.exhibitday.Call", "Page<": "com.exhibitday.Page", "DownloadedFile": "com.exhibitday.DownloadedFile"}


def save(folder, package, name, lines, extra=()):
    body = "\n".join(lines)
    code = "\n".join(l for l in lines if not l.strip().startswith("/**"))
    found = sorted({v for k, v in IMPORTS.items() if k in code} | {e for e in extra if __import__("re").search(rf"\b{e.split('.')[-1]}\b", code)})
    text = HEADER + f"package com.exhibitday.{package};\n\n" + "".join(f"import {i};\n" for i in found) + ("\n" if found else "") + body + "\n"
    (folder / package / f"{name}.java").write_text(text, encoding="utf-8", newline="\n")


def write_model(folder, s):
    out = [doc(s.doc or f"{s.name} record.", ""), f"public final class {s.name} {{"]
    for f in s.fields:
        out.append(f'    @JsonProperty("{f.api}") private {model_type(f.type)} {camel(f.api)};')
    out += ["    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();", ""]
    for f in s.fields:
        note = f.doc or ""
        if not f.required or f.type.nullable:
            note = (note + " " if note else "") + "Can be null."
        if note:
            out.append(doc(note, "    "))
        out += [f"    public {model_type(f.type)} get{pascal(f.api)}() {{ return {camel(f.api)}; }}", ""]
    out += ["    /** Anything the API sent that this version of the library does not know. */",
            "    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }", "",
            "    @JsonAnySetter", "    void add(String name, JsonNode value) { additionalProperties.put(name, value); }", "}"]
    save(folder, "models", s.name, out)


def write_values(folder, name, fields, summary, dynamic=False, cost=False):
    out = [doc(summary, ""), f"public final class {name} extends RequestValues {{"]
    if cost:
        out += ["    /** A cost with no cost center split. */", f"    public static {name} of(BigDecimal amount) {{ return new {name}().amount(amount); }}", ""]
    for f in fields:
        for i, t in enumerate(input_types(f.type)):
            text = ("Required. " if f.required else "") + f.doc
            if text:
                out.append(doc(text, "    "))
            out += [f'    public {name} {camel(f.name)}({t} value) {{ put("{f.api}", value); return this; }}', ""]
            if t == "Long":
                out += [f'    public {name} {camel(f.name)}(long value) {{ put("{f.api}", value); return this; }}', ""]
    if dynamic:
        out += ["    /** Sets a custom field by its ID. Null clears it. */", f'    public {name} customField(long id, Object value) {{ put("custom_" + id, value); return this; }}', ""]
    # With two setters, a bare null does not say which one is meant, so clearing gets its own method.
    if any(len(input_types(f.type)) > 1 and "FileUpload" not in input_types(f.type) or input_types(f.type)[0] == "Long" for f in fields):
        out += ["    /** Sends null for one value, by its API name, which clears what is saved. */", f"    public {name} clear(String name) {{ put(name, null); return this; }}", ""]
    out[-1] = "}"
    save(folder, "requests", name, out)


def plan(m, r):
    prefix = r.class_name + pascal(m.name)
    if m.has_body:
        return [], prefix + "Request", m.fields
    direct = [f for f in m.fields if f.required]
    rest = [f for f in m.fields if not f.required]
    return direct, prefix + "Request" if rest else None, rest


def write_method(folder, m, r):
    direct, values, fields = plan(m, r)
    if values:
        write_values(folder, values, fields, f"Values for {'.'.join(camel(p) for p in r.path + (m.name,))}.", m.dynamic)
    keyed = m.retry == "safe_with_idempotency_key"
    item = model_type(m.page_item) if m.page_item else None
    if m.binary:
        returns, reader = "DownloadedFile", None
    elif item:
        returns, reader = f"Page<{item}>", f"Transport.page({item}.class)"
    elif m.returns.kind == "array":
        returns, reader = f"List<{m.returns.item.name}>", f"Transport.list({m.returns.item.name}.class)"
    else:
        returns, reader = m.returns.name, f"Transport.type({m.returns.name}.class)"
    args = [f"{'long' if input_types(f.type)[0] == 'Long' else input_types(f.type)[0]} {camel(f.name)}" for f in direct]
    names = [camel(f.name) for f in direct]
    name = {"export": "export", "import_from_event": "importFromEvent"}.get(m.name, camel(m.name))
    comment = ["    /**", f"     * {clean(m.summary)}.", "     *", f'     * @see <a href="{m.url.replace("&", "&amp;")}">API reference</a>', "     */"]
    out = []
    if values and not any(f.required for f in fields):
        # Shorter form without the optional values.
        out += comment + [f"    public {returns} {name}({', '.join(args)}) {{ return {name}({', '.join(names + ['new ' + values + '()'])}); }}", ""]
    full = args + ([f"{values} request"] if values else [])
    call = f'new Call("{m.verb}", "{m.path}", Call.Retry.{m.retry.upper()})'
    lines = []
    if m.has_body:
        needed = ", ".join(f'"{f.api}"' for f in m.fields if f.required)
        if needed:
            lines.append(f"        request.require({needed});")
        call += f".{'form' if m.multipart else 'body'}(request.asMap())"
    elif direct or values or m.fixed:
        lines.append(f"        Map<String, Object> query = {'request.asMap()' if values else 'new LinkedHashMap<>()'};")
        lines += [f'        query.put("{f.api}", {camel(f.name)});' for f in direct] + [f'        query.put("{k}", true);' for k in m.fixed]
        call += ".query(query)"
    if keyed:
        out += comment + [f"    public {returns} {name}({', '.join(full)}) {{ return {name}({', '.join(names + (['request'] if values else []) + ['null'])}); }}", ""]
        comment = comment[:1] + [comment[1] + " Send the same idempotency key if you repeat the call later."] + comment[2:]
        full.append("String idempotencyKey")
        call += ".idempotencyKey(idempotencyKey)"
    send = f"transport.download({call})" if m.binary else f"transport.send({call}, {reader})"
    out += comment + [f"    public {returns} {name}({', '.join(full)}) {{"] + lines + [f"        return {send};", "    }", ""]
    if m.paged:
        every = {"list": "listAll", "list_lites": "listAllLites", "search": "searchAll"}[m.name]
        comment = ["    /**", f"     * {clean(m.summary)}. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.", "     *", comment[3], "     */"]
        out += comment + [f"    public Iterable<{item}> {every}({', '.join(args)}) {{ return {every}({', '.join(names + ['new ' + values + '()'])}); }}", ""]
        out += comment + [f"    public Iterable<{item}> {every}({', '.join(args + [values + ' request'])}) {{", "        Map<String, Object> query = request.asMap();"]
        out += [f'        query.put("{f.api}", {camel(f.name)});' for f in direct] + [f'        query.put("{k}", true);' for k in m.fixed]
        out += [f'        return Transport.pages(values -> transport.<Page<{item}>>send(new Call("{m.verb}", "{m.path}", Call.Retry.{m.retry.upper()}).query(values), Transport.page({item}.class)), query, 100);', "    }", ""]
    return out


def write(api, folder):
    target = Path(folder) / "src" / "main" / "java" / "com" / "exhibitday"
    for package in ("models", "requests", "resources"):
        (target / package).mkdir(parents=True, exist_ok=True)
        for old in (target / package).glob("*.java"):
            old.unlink()
    for s in api.schemas.values():
        if s.is_input:
            write_values(target, s.name, s.fields, s.doc or "Part of a request.", cost=s.name in ("CostInput", "AssetCostInput"))
        else:
            write_model(target, s)
    for r in api.resources() + [api.root]:
        name = f"{r.class_name}Resource" if r.path else "RootResource"
        out = [doc("Calls for " + " ".join(r.path).replace("_", " ") + "." if r.path else "The calls every client has.", ""), f"public {'final' if r.path else 'abstract'} class {name} {{", "    private final Transport transport;"]
        out += [f"    private final {c.class_name}Resource {camel(k)};" for k, c in r.children.items()]
        out += ["", f"    {'' if r.path else 'protected '}{name}(Transport transport) {{", "        this.transport = transport;"]
        out += [f"        this.{camel(k)} = new {c.class_name}Resource(transport);" for k, c in r.children.items()] + ["    }", ""]
        for k, c in r.children.items():
            out += [f"    public {c.class_name}Resource {camel(k)}() {{ return {camel(k)}; }}", ""]
        for m in r.methods:
            out += write_method(target, m, r)
        out[-1] = "}"
        extra = [f"com.exhibitday.models.{s.name}" for s in api.schemas.values() if not s.is_input]
        extra += [f"com.exhibitday.requests.{plan(m, r)[1]}" for m in r.methods if plan(m, r)[1]]
        save(target, "resources", name, out, extra)
