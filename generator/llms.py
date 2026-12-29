"""Writes llms.txt (a short start) and llms-full.txt (examples, every call and every record) for each language, for AI coding assistants."""
import importlib
from pathlib import Path

import guides
from model import pascal

RULES = {
    "python": ["Calls are synchronous. Records are plain dicts: read them with `event[\"name\"]`.",
               "Leave an argument out to keep a saved value. Pass `None` to clear it.",
               "Lists return a `Page` you can loop over. `list_all` reads every page.",
               "Errors: `NotFoundError`, `BadRequestError`, `AuthenticationError`, `ConflictError`, `RateLimitError` and `ServerError` are all `APIError`, with `status_code`, `error_code` and `request_id`. `ExhibitDayConnectionError` means no answer arrived.",
               "A file is a `pathlib.Path`, a file opened in binary mode, or a `(name, bytes)` tuple."],
    "javascript": ["ES modules only. Every call returns a promise. Records use the API's own snake_case field names; methods are camelCase.",
                   "Leave a value out to keep it. Send `null` to clear it.",
                   "Lists return `{ list_data, has_more, total_records }`. `listAll` is an async iterator that reads every page.",
                   "Errors: `NotFoundError`, `BadRequestError`, `AuthenticationError`, `ConflictError`, `RateLimitError` and `ServerError` are all `APIError`, with `statusCode`, `errorCode` and `requestId`. `ExhibitDayConnectionError` means no answer arrived.",
                   "A file is a `File`, or `{ filename, content }`.", "Use it on a server only, never in a browser."],
    "dotnet": ["Every call is asynchronous and ends in `Async`. Values to send go in a request class with the same name as the call, such as `TasksCreateRequest`.",
               "Leave a property unset to keep a saved value. Set it to `null` to clear it.",
               "Lists return a `Page<T>` with `ListData`. `ListAllAsync` reads every page with `await foreach`.",
               "Errors: `NotFoundException`, `BadRequestException`, `AuthenticationException`, `ConflictException`, `RateLimitException` and `ServerException` are all `ApiException`, with `StatusCode`, `ErrorCode` and `RequestId`. `ExhibitDayConnectionException` means no answer arrived.",
               "The Task record's class is `TaskItem`. A file is a `FileUpload`."],
    "java": ["Values to send go in a request class in `com.exhibitday.requests`, such as `new TasksCreateRequest().name(\"...\")`. Records are in `com.exhibitday.models` and have getters.",
             "Leave a value unset to keep what is saved. Call `clear(\"api_field_name\")` to clear it.",
             "Lists return a `Page<T>` you can loop over. `listAll` reads every page.",
             "Errors: `ApiException.NotFound`, `.BadRequest`, `.Authentication`, `.Conflict`, `.RateLimit` and `.Server` are all `ApiException`, with `getStatusCode()`, `getErrorCode()` and `getRequestId()`. `ExhibitDayConnectionException` means no answer arrived.",
             "A file is a `FileUpload`."],
    "ruby": ["Records are hashes with symbol keys: `event[:name]`.",
             "Leave an argument out to keep a saved value. Pass `nil` to clear it.",
             "Lists return a `Page` you can loop over. `list_all` reads every page.",
             "Errors: `ExhibitDay::NotFoundError`, `BadRequestError`, `AuthenticationError`, `ConflictError`, `RateLimitError` and `ServerError` are all `ExhibitDay::APIError`, with `status_code`, `error_code` and `request_id`. `ExhibitDay::ConnectionError` means no answer arrived.",
             "A file is a `Pathname`, an open file, or a `[name, bytes]` pair."],
}
CREATE = {
    "python": "Creates take `idempotency_key=`: send the same key within 24 hours and the record is not added twice. Asset custom fields go in `custom_fields={field_id: value}`.",
    "javascript": "Creates take `{ idempotencyKey }` as the last argument: send the same key within 24 hours and the record is not added twice. Asset custom fields go in `custom_fields: { [fieldId]: value }`.",
    "dotnet": "Creates take `idempotencyKey:`: send the same key within 24 hours and the record is not added twice. Set Asset custom fields with `.SetCustomField(fieldId, value)` on the request.",
    "java": "Creates take an idempotency key as the last argument: send the same key within 24 hours and the record is not added twice. Set Asset custom fields with `.customField(fieldId, value)` on the request.",
    "ruby": "Creates take `idempotency_key:`: send the same key within 24 hours and the record is not added twice. Asset custom fields go in `custom_fields: { field_id => value }`.",
}
ALL = {"list": "list_all", "list_lites": "list_all_lites", "search": "search_all"}


def camel(text):
    p = pascal(text)
    return p[:1].lower() + p[1:]


def signature(key, m, r, name=None):
    """How a call looks in one language, with optional values in square brackets."""
    writer = importlib.import_module(f"write_{key}")
    skip = ("limit", "offset") if name else ()
    fields = [f for f in m.fields if f.name not in skip]
    needed, rest = [f for f in fields if f.required], [f for f in fields if not f.required]
    name = name or m.name
    if key in ("python", "ruby"):
        mark = ":" if key == "ruby" else "="
        first = [f.name for f in needed] if not m.has_body else [f.name + mark for f in needed]
        path, parts = ".".join(r.path + (name,)), first + [f"[{f.name}{mark}]" for f in rest]
    elif key == "javascript":
        direct, others, params = writer.plan(m, r)
        others = [f for f in others if f.name not in skip]
        path = ".".join(camel(p) for p in r.path + (name,))
        inside = ", ".join(f.name if f.required else f"[{f.name}]" for f in others)
        parts = [camel(f.name) for f in direct] + ([f"{{ {inside} }}"] if inside else [])
    elif key == "java":
        direct, request, others = writer.plan(m, r)
        path = ".".join([writer.camel(p) + "()" for p in r.path] + [writer.camel(name)])
        parts = [writer.camel(f.name) for f in direct]
        if request:
            parts.append(f"new {request}()" + "".join(f".{writer.camel(f.name)}(...)" if f.required else f" [.{writer.camel(f.name)}(...)]" for f in others if f.name not in skip))
    else:
        direct, named, request, others = writer.plan(m, r)
        path = ".".join([pascal(p) for p in r.path] + [pascal(name) + "Async"])
        parts = [writer.camel(f.name).lstrip("@") for f in direct]
        if request:
            shown = ", ".join(pascal(f.name) if f.required else f"[{pascal(f.name)}]" for f in others if f.name not in skip)
            parts.append(f"new {request} {{ {shown} }}")
        parts += [f"[{writer.camel(f.name).lstrip('@')}]" for f in named if f.name not in skip]
    return f"client.{path}({', '.join(parts)})"


def kind(t):
    if t.kind == "array":
        return f"list of {kind(t.item)}"
    if t.kind in ("ref", "cost") and t.name:
        return ("number or " if t.kind == "cost" else "") + t.name
    return "date" if t.kind == "string" and t.date else {"int32": "integer", "any": "any value"}.get(t.kind, t.kind)


def field(key, f):
    return pascal(f.api) if key == "dotnet" else f"get{pascal(f.api)}()" if key == "java" else f.api


def answer(m):
    return "a downloaded file" if m.binary else f"Page of {kind(m.page_item)}" if m.page_item else kind(m.returns)


def start(key):
    name, fence, install, needs = guides.LANGUAGES[key]
    out = [f"# ExhibitDay API client for {name}", "",
           "> ExhibitDay is trade show planning, project management, and event team collaboration software for exhibitors. "
           f"This is the official {name} library for the ExhibitDay API.", "",
           f"- Install: `{install or 'com.exhibitday:exhibitday (Maven Central)'}`. Needs {needs}.",
           "- Key: Workspace Settings > API & Integrations > API Access in ExhibitDay. Plans that include API access: https://www.exhibitday.com/Plans. The client reads the `EXHIBITDAY_API_KEY` environment variable. Never put the key in code, a web page or a mobile app.",
           "- Retries: the library waits and tries again by itself when that is safe. Don't add your own retry loop.",
           "- Rate limit: 50 calls per second per workspace by default."]
    return out + [f"- {rule}" for rule in RULES[key] + [CREATE[key]]] + [""]


def write(api, root):
    root = Path(root)
    for key in guides.LANGUAGES:
        fence = guides.LANGUAGES[key][1]
        short = start(key) + ["## Example", "", f"### {guides.TASKS[0][0]}", "", f"```{fence}", guides.TASKS[0][2][key], "```", "", "## More", "",
                              "- `llms-full.txt`, next to this file: more examples, every call and every record's fields",
                              f"- [Guide]({guides.REPO}/blob/main/{key}/README.md): examples of common trade show tasks",
                              "- [API reference for AI tools](https://api.exhibitday.com/llms.txt): rules and limits of every call",
                              "- [ExhibitDay MCP server](https://mcp.exhibitday.com/llms.txt): use ExhibitDay from an AI assistant without code"]
        full = start(key) + ["## Examples", ""]
        for title, about, code in guides.TASKS:
            full += [f"### {title}", "", about, "", f"```{fence}", code[key], "```", ""]
        if key == "javascript":
            full += [f"### {guides.NEXT[0]}", "", guides.NEXT[1], "", f"```{fence}", guides.NEXT[2], "```", ""]
        full += ["## Every call", "", "Values in square brackets are optional.", ""]
        for r in sorted(api.resources(), key=lambda r: r.path) + [api.root]:
            if not r.methods:
                continue
            full += [f"### {' '.join(r.path).replace('_', ' ').capitalize() if r.path else 'Search'}", ""]
            for m in r.methods:
                full.append(f"- `{signature(key, m, r)}` returns {answer(m)}. {m.summary}. [Reference]({m.url})")
                if m.paged:
                    full.append(f"- `{signature(key, m, r, ALL[m.name])}` reads every page of the same list.")
            full.append("")
        sent = [s for s in api.schemas.values() if s.is_input]
        got = [s for s in api.schemas.values() if not s.is_input]
        for title, schemas in (("Records you receive", got), ("Values inside a request", sent)):
            full += [f"## {title}", ""]
            for s in sorted(schemas, key=lambda s: s.name):
                shown = "TaskItem" if key == "dotnet" and s.name == "Task" else s.name
                full.append(f"- **{shown}:** " + ", ".join(f"{field(key, f) if not s.is_input or key != 'java' else camel(f.api)} ({kind(f.type)})" for f in s.fields))
            full.append("")
        for file, lines in (("llms.txt", short), ("llms-full.txt", full)):
            (root / key / file).write_text("\n".join(lines).rstrip() + "\n", encoding="utf-8", newline="\n")
    index = ["# ExhibitDay API client libraries", "",
             "> ExhibitDay is trade show planning, project management, and event team collaboration software for exhibitors. "
             "These are the official libraries for the ExhibitDay API.", ""]
    raw = guides.REPO.replace("github.com", "raw.githubusercontent.com") + "/main"
    index += [f"- [{v[0]}]({raw}/{k}/llms.txt): install, rules and an example ([every call and record]({raw}/{k}/llms-full.txt))" for k, v in guides.LANGUAGES.items()]
    (root / "llms.txt").write_text("\n".join(index) + "\n", encoding="utf-8", newline="\n")
