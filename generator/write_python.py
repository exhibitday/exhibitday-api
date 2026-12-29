"""Writes types.py and _resources.py for the Python package."""
from pathlib import Path

HEADER = "# Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.\n"


def doc(text):
    return text.replace("\\", "\\\\").replace('"""', "'''")


def py_type(t, is_input):
    base = {"string": "str", "integer": "int", "int32": "int", "number": "float", "boolean": "bool", "any": "Any",
            "file": "FileInput"}.get(t.kind)
    if t.kind == "string" and t.date and is_input:
        base = "Date"
    if t.kind == "ref":
        base = t.name
    if t.kind == "cost":
        base = f"Union[float, Decimal, {t.name}]"
    if t.kind == "array":
        base = f"{'Sequence' if is_input else 'List'}[{py_type(t.item, is_input)}]"
        if t.item.kind == "file":
            base = f"Union[FileInput, {base}]"
    return f"Optional[{base}]" if t.nullable and base != "Any" else base


def write_types(api):
    out = [HEADER, '"""The records the API sends and accepts. Each one is a plain dict; these classes describe its keys."""',
           "from __future__ import annotations\n", "import sys", "from decimal import Decimal", "from typing import Any, List, Optional, Sequence, TypedDict, Union\n",
           "from ._core import Date\n", "if sys.version_info >= (3, 11):", "    from typing import NotRequired", "else:",
           "    from typing_extensions import NotRequired\n"]
    for s in sorted(api.schemas.values(), key=lambda s: s.name):
        out.append(f"\nclass {s.name}(TypedDict):")
        if s.doc:
            out.append(f'    """{doc(s.doc)}"""\n')
        for f in s.fields:
            t = py_type(f.type, s.is_input)
            out.append(f"    {f.api}: {t if f.required else f'NotRequired[{t}]'}")
            if f.doc:
                out.append(f'    """{doc(f.doc)}"""')
        out.append("")
    names = ", ".join(f'"{n}"' for n in sorted(api.schemas))
    out.append(f"\n__all__ = [{names}]")
    return "\n".join(out) + "\n"


def argument(f, positional):
    t = py_type(f.type, True)
    if f.required:
        return f"{f.name}: {t}"
    return f"{f.name}: Union[{t}, NotGiven] = NOT_GIVEN"


def docstring(m, fields, extra=()):
    lines = [f'        """{doc(m.summary)}.', ""]
    described = [(f.name, f.doc) for f in fields if f.doc] + list(extra)
    if described:
        lines += ["        Args:"] + [f"            {n}: {doc(d)}" for n, d in described] + [""]
    return lines + [f"        {m.url}", '        """']


def write_method(m, fields=None):
    fields = m.fields if fields is None else fields
    positional = [f for f in fields if f.required] if not m.has_body else []
    named = [f for f in fields if f not in positional]
    args = ["self"] + [argument(f, True) for f in positional]
    extra = []
    tail = [argument(f, False) for f in named]
    if m.dynamic:
        tail.append("custom_fields: Optional[Mapping[int, Any]] = None")
        extra.append(("custom_fields", "Custom field values, keyed by custom field ID."))
    if m.retry == "safe_with_idempotency_key":
        tail.append("idempotency_key: Optional[str] = None")
        extra.append(("idempotency_key", "Your own key for this create. Send the same one if you repeat the call later. "
                                         "Leave it out and the library makes one."))
    if tail:
        args += ["*"] + tail
    returns = "DownloadedFile" if m.binary else f"Page[{py_type(m.page_item, False)}]" if m.page_item else py_type(m.returns, False)
    out = [f"    def {m.name}("] + [f"        {a}," for a in args] + [f"    ) -> {returns}:"] + docstring(m, fields, extra)

    def mapping(where):
        parts = [f'"{f.api}": {f.name}' for f in fields if f.where == where]
        parts += [f'"{k}": True' for k in m.fixed] if where == "query" else []
        return "{" + ", ".join(parts) + "}" if parts else None

    call = [f'"{m.verb}", "{m.path}"', f'retry="{m.retry}"']
    if mapping("query"):
        call.append(f"query={mapping('query')}")
    if m.has_body:
        body = mapping("form" if m.multipart else "body") or "{}"
        if m.dynamic:
            body = body[:-1] + ', **{f"custom_{k}": v for k, v in (custom_fields or {}).items()}}'
        call.append(f"{'form' if m.multipart else 'body'}={body}")
    if m.retry == "safe_with_idempotency_key":
        call.append("idempotency_key=idempotency_key")
    if m.binary:
        call.append("binary=True")
    request = "self._transport.request(\n            " + ",\n            ".join(call) + ")"
    out.append(f"        return {'Page(' + request + ')' if m.page_item else request}")
    if m.paged:
        out += [""] + write_all(m, fields, positional, named, returns)
    return out


def write_all(m, fields, positional, named, returns):
    """The matching method that reads every page."""
    name = {"list": "list_all", "list_lites": "list_all_lites", "search": "search_all"}[m.name]
    named = [f for f in named if f.name not in ("limit", "offset")]
    args = ["self"] + [argument(f, True) for f in positional] + ["*"] + [argument(f, False) for f in named] + ["page_size: int = 100"]
    keep = [f for f in fields if f.name not in ("limit", "offset")]
    item = py_type(m.page_item, False)
    out = [f"    def {name}("] + [f"        {a}," for a in args] + [f"    ) -> Iterator[{item}]:"]
    out += docstring(m, keep, [("page_size", "How many records to read at a time.")])
    out[-len(docstring(m, keep, [("page_size", "How many records to read at a time.")]))] = \
        f'        """{doc(m.summary)}. Reads every page for you, one page at a time as you loop.'
    passed = [f.name for f in positional] + [f"{f.name}={f.name}" for f in named] + ["limit=page_size", "offset=offset"]
    out.append(f"        return pages(lambda offset: self.{m.name}({', '.join(passed)}), 0)")
    return out


def write_resources(api):
    out = [HEADER, "from __future__ import annotations\n",
           "from decimal import Decimal", "from typing import Any, Iterator, List, Mapping, Optional, Sequence, Union\n",
           "from ._core import NOT_GIVEN, Date, DownloadedFile, FileInput, NotGiven, Page, Transport, pages",
           "from .types import *  # noqa: F401,F403\n"]
    for r in sorted(api.resources(), key=lambda r: -len(r.path)):
        out.append(f"\nclass {r.class_name}Resource:")
        out += ["    def __init__(self, transport: Transport) -> None:", "        self._transport = transport"]
        out += [f"        self.{k} = {c.class_name}Resource(transport)" for k, c in r.children.items()]
        for m in r.methods:
            out += [""] + write_method(m)
        out.append("")
    out += ["\nclass RootResource:", "    def __init__(self, transport: Transport) -> None:", "        self._transport = transport"]
    out += [f"        self.{k} = {c.class_name}Resource(transport)" for k, c in api.root.children.items()]
    for m in api.root.methods:
        out += [""] + write_method(m)
    return "\n".join(out) + "\n"


def write(api, folder):
    target = Path(folder) / "src" / "exhibitday"
    for name, text in (("types.py", write_types(api)), ("_resources.py", write_resources(api))):
        (target / name).write_text(text, encoding="utf-8", newline="\n")
