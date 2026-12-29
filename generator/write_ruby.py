"""Writes resources.rb for the Ruby gem. Records are plain hashes, so the comments describe their keys."""
from pathlib import Path

HEADER = "# frozen_string_literal: true\n\n# Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.\n"


def kind(t, api=None):
    base = {"string": "String", "integer": "Integer", "int32": "Integer", "number": "Numeric", "boolean": "Boolean", "any": "Object",
            "file": "Pathname, File, Array(String, String)", "cost": "Numeric, Hash", "ref": "Hash"}.get(t.kind)
    if t.kind == "string" and t.date:
        base = "String, Date"
    if t.kind == "array":
        base = kind(t.item) + ", Array" if t.item.kind == "file" else f"Array<{kind(t.item)}>"
    return base


def keys(t, api):
    """The keys of a record, for the comment above a method."""
    schema = api.schemas.get(t.name) if t.kind == "ref" else None
    return ", ".join(f.api for f in schema.fields) if schema else ""


def comment(m, fields, returns, api, pad, summary=None):
    out = [f"{pad}# {summary or m.summary + '.'}", f"{pad}#"]
    item = m.page_item or (m.returns.item if m.returns and m.returns.kind == "array" else m.returns)
    if not m.binary and item and keys(item, api):
        out += [f"{pad}# Each record has these keys: {keys(item, api)}." if m.page_item or m.returns.kind == "array" else f"{pad}# Keys: {keys(item, api)}.", f"{pad}#"]
    for f in fields:
        t = f.type.item if f.type.kind == "array" else f.type
        inside = f" Keys: {keys(t, api)}." if t.kind in ("ref", "cost") and keys(t, api) else ""
        if t.kind == "cost" and t.name in api.schemas:
            inside = " A number, or a Hash with: " + ", ".join(x.api for x in api.schemas[t.name].fields) + "."
        out.append(f"{pad}# @param {f.name} [{kind(f.type)}] {f.doc}{inside}".rstrip())
    return out + [f"{pad}# @return [{returns}]", f"{pad}# @see {m.url}"]


def write_method(m, api):
    pad = "    "
    positional = [f for f in m.fields if f.required] if not m.has_body else []
    named = [f for f in m.fields if f not in positional]
    args = [f.name for f in positional] + [f"{f.name}:" for f in named if f.required] + [f"{f.name}: NOT_GIVEN" for f in named if not f.required]
    returns = "DownloadedFile" if m.binary else "Page" if m.page_item else "Array<Hash>" if m.returns.kind == "array" else "Hash"
    out = comment(m, positional + named, returns, api, pad)
    at = len(out) - 2
    if m.dynamic:
        args.append("custom_fields: {}")
        out.insert(at, f"{pad}# @param custom_fields [Hash] custom field values, keyed by custom field ID")
    if m.retry == "safe_with_idempotency_key":
        args.append("idempotency_key: nil")
        out.insert(at, f"{pad}# @param idempotency_key [String, nil] your own key for this create. Send the same one if you repeat the call later.")

    def mapping(where):
        parts = [f'"{f.api}": {f.name}' for f in m.fields if f.where == where] + ([f'"{k}": true' for k in m.fixed] if where == "query" else [])
        return "{ " + ", ".join(parts) + " }" if parts else None

    call = [f":{m.verb.lower()}", f'"{m.path}"', f"retries: :{m.retry}"]
    if mapping("query"):
        call.append(f"query: {mapping('query')}")
    if m.has_body:
        body = mapping("form" if m.multipart else "body") or "{}"
        if m.dynamic:
            body += '.merge(custom_fields.to_h { |id, value| [:"custom_#{id}", value] })'
        call.append(f"{'form' if m.multipart else 'body'}: {body}")
    if m.retry == "safe_with_idempotency_key":
        call.append("idempotency_key: idempotency_key")
    if m.binary:
        call.append("binary: true")
    send = f"@transport.request({', '.join(call)})"
    out += [f"{pad}def {m.name}{'(' + ', '.join(args) + ')' if args else ''}", f"{pad}  {'Page.new(' + send + ')' if m.page_item else send}", f"{pad}end"]
    if m.paged:
        name = {"list": "list_all", "list_lites": "list_all_lites", "search": "search_all"}[m.name]
        named = [f for f in named if f.name not in ("limit", "offset")]
        out += [""] + comment(m, positional + named, "Enumerator<Hash>", api, pad, m.summary + ". Reads every page for you, one page at a time as you loop.")
        out.insert(len(out) - 2, f"{pad}# @param page_size [Integer] how many records to read at a time")
        args = [f.name for f in positional] + [f"{f.name}: NOT_GIVEN" for f in named] + ["page_size: 100"]
        passed = [f.name for f in positional] + [f"{f.name}: {f.name}" for f in named] + ["limit: page_size", "offset: offset"]
        out += [f"{pad}def {name}({', '.join(args)}, &block)", f"{pad}  records = @transport.pages {{ |offset| {m.name}({', '.join(passed)}) }}",
                f"{pad}  block ? records.each(&block) : records", f"{pad}end"]
    return out


def write(api, folder):
    out = [HEADER, "module ExhibitDay"]
    for r in sorted(api.resources(), key=lambda r: -len(r.path)) + [api.root]:
        name = f"{r.class_name}Resource" if r.path else "RootResource"
        out.append(f"  # Calls for {' '.join(r.path).replace('_', ' ')}." if r.path else "  # The calls every client has.")
        out.append(f"  class {name}")
        for k, c in r.children.items():
            out += [f"    # @return [{c.class_name}Resource]", f"    attr_reader :{k}", ""]
        out += ["    # @api private", "    def initialize(transport)", "      @transport = transport"] + [f"      @{k} = {c.class_name}Resource.new(transport)" for k, c in r.children.items()] + ["    end"]
        for m in r.methods:
            out += [""] + write_method(m, api)
        out += ["  end", ""]
    out[-1] = "end"
    (Path(folder) / "lib" / "exhibitday" / "resources.rb").write_text("\n".join(out) + "\n", encoding="utf-8", newline="\n")
