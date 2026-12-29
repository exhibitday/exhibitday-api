"""Reads the ExhibitDay OpenAPI description into a small model the language writers share."""
import json
import re
from pathlib import Path

# Fields the API leaves out of an answer when they do not apply. The description does not say which ones.
OPTIONAL = json.loads((Path(__file__).resolve().parent / "optional_fields.json").read_text(encoding="utf-8"))

RENAMES = {"AspNetUser": "User", "AspNetUserReferenced": "UserReference"}

# Paths whose place in the SDK is clearer than the path itself.
MOVED = {
    "events/custom_fields/file_attachment": "events/custom_field_files",
    "events/information/file_attachment": "events/information_files",
    "events/booth/invoice_attachment": "events/booth_invoice",
    "assets/custom_fields/file_attachment": "assets/custom_field_files",
    "assets/reservation_logistical_records": "assets/reservations/logistical_records",
    "assets/cancel_reservation": "assets/reservations/cancel",
    "assets/reservation_cancellation_inventory_options": "assets/reservations/cancellation_inventory_options",
}
ACTIONS = {"info": "get", "download": "download", "export": "export", "copy": "copy", "archive": "archive",
           "unarchive": "unarchive", "resend": "resend", "import_from_event": "import_from_event", "order": "reorder",
           "cancel": "cancel", "cancellation_inventory_options": "cancellation_inventory_options"}

# Options that change the shape of an answer or an error. The SDK always asks for one shape.
SKIPPED_PARAMS = {"$result_format", "$on_error_return_empty_result", "$include_error_list_in_response_message",
                  "$ignore_params_with_empty_values", "If-None-Match", "Idempotency-Key"}
PAGE_FIELDS = {"records_found", "total_records", "has_more", "list_type", "list_data"}


def pascal(name):
    return "".join(p[:1].upper() + p[1:] for p in re.split(r"[^A-Za-z0-9]+", name) if p)


def first_sentences(text, limit=320):
    text = re.sub(r"\s+", " ", (text or "").split("\n\n")[0]).strip().replace("](/", "](https://api.exhibitday.com/")
    if len(text) <= limit:
        return text
    cut = text[:limit]
    end = max(cut.rfind(". "), cut.rfind("; "))
    return cut[:end + 1].rstrip(";") if end > 60 else cut.rsplit(" ", 1)[0] + "..."


class Type:
    """kind: string, integer, int32, number, boolean, any, ref, array, cost"""

    def __init__(self, kind, name=None, item=None, nullable=False, date=False):
        self.kind, self.name, self.item, self.nullable, self.date = kind, name, item, nullable, date


class Field:
    def __init__(self, api, type_, required=False, doc="", where="body"):
        self.api, self.type, self.required, self.doc, self.where = api, type_, required, doc, where
        self.name = api.lstrip("$")


class Schema:
    def __init__(self, name, doc=""):
        self.name, self.doc, self.fields, self.is_input = name, doc, [], False


class Method:
    pass


class Resource:
    def __init__(self, path):
        self.path, self.methods, self.children = path, [], {}

    @property
    def class_name(self):
        return "".join(pascal(p) for p in self.path)


class Api:
    def __init__(self, spec):
        self.spec = spec
        self.raw = spec["components"]["schemas"]
        self.schemas = {}
        self.root = Resource(())
        self.operations = 0
        for path, verbs in spec["paths"].items():
            for verb, op in verbs.items():
                self.add(verb, path, op)
                self.operations += 1

    # ---- schemas ----
    def rename(self, name):
        if name in RENAMES:
            return RENAMES[name]
        for old, new in (("AspNetUser", "User"), ("Referenced", "Reference")):
            name = name.replace(old, new)
        return name

    def base_name(self, name):
        if name == "RecordRevisionStatusResponse":
            return "StatusResponse"
        return name[:-len("WithRecordRevision")] if name.endswith("WithRecordRevision") and \
            name[:-len("WithRecordRevision")] in self.raw else name

    def ref(self, raw_name, is_input=False):
        raw_name = self.base_name(raw_name)
        name = self.rename(raw_name)
        if name not in self.schemas:
            source = self.raw[raw_name]
            schema = self.schemas[name] = Schema(name)
            schema.raw_name = raw_name
            schema.is_input = is_input
            self.fill(schema, source, is_input)
            twin = "RecordRevisionStatusResponse" if raw_name == "StatusResponse" else raw_name + "WithRecordRevision"
            if twin in self.raw and "record_revision" not in source["properties"]:
                schema.fields.append(Field("record_revision", Type("string", nullable=True), False,
                                           "Identifies this version of the record. Included when you ask for it."))
        elif self.schemas[name].raw_name != raw_name:
            raise ValueError(f"two schemas are both named {name}")
        return name

    def fill(self, schema, source, is_input):
        required = set(source.get("required", []))
        for key, value in source.get("properties", {}).items():
            schema.fields.append(Field(key, self.type(value, schema.name + pascal(key), is_input),
                                       key in required if is_input else key not in OPTIONAL.get(schema.raw_name, ()), first_sentences(value.get("description"))))

    def type(self, s, hint, is_input=False):
        nullable = bool(s.get("nullable"))
        if "$ref" in s:
            raw = s["$ref"].split("/")[-1]
            return Type("ref", self.ref(raw, is_input), nullable=bool(self.raw[raw].get("nullable")))
        options = s.get("anyOf") or s.get("oneOf")
        if options and "type" not in s:
            nullable = nullable or any(o.get("nullable") for o in options)
            kinds = {o.get("type") for o in options}
            if {"number", "object"} <= kinds:
                obj = next(o for o in options if o["type"] == "object")
                name = "CostInput" if "cost_center_breakdown" in obj["properties"] else "AssetCostInput"
                self.inline(name, obj)
                return Type("cost", name, nullable=nullable)
            if "array" in kinds:
                chosen = self.type(next(o for o in options if o.get("type") == "array"), hint, is_input)
                chosen.nullable = nullable
                return chosen
            raise ValueError(f"unexpected choice at {hint}: {kinds}")
        kind = s.get("type")
        if kind == "array":
            item = self.type(s["items"], hint + "Item", is_input)
            item.nullable = False
            return Type("array", item=item, nullable=nullable)
        if kind == "object":
            if not s.get("properties"):
                return Type("any", nullable=True)
            self.inline(hint, s, is_input)
            return Type("ref", hint, nullable=nullable)
        if kind == "integer":
            return Type("int32" if s.get("format") == "int32" else "integer", nullable=nullable)
        if kind in ("number", "boolean"):
            return Type(kind, nullable=nullable)
        if kind == "string":
            return Type("file" if s.get("format") == "binary" else "string", nullable=nullable, date=s.get("format") == "date")
        return Type("any", nullable=True)

    def inline(self, name, source, is_input=True):
        signature = sorted(source["properties"])
        if name in self.schemas:
            if self.schemas[name].signature != signature:
                raise ValueError(f"{name} has two shapes")
            return
        schema = self.schemas[name] = Schema(name, first_sentences(source.get("description")))
        schema.raw_name, schema.signature, schema.is_input = name, signature, is_input
        self.fill(schema, source, is_input)

    # ---- operations ----
    def add(self, verb, path, op):
        place = path[len("/v1/"):]
        for old, new in MOVED.items():
            if place == old or place.startswith(old + "/"):
                place = new + place[len(old):]
        parts = ["invoice" if p == "invoice_attachment" else p for p in place.split("/")]
        body = op.get("requestBody", {}).get("content", {})
        multipart = "multipart/form-data" in body
        params = {p["name"]: p for p in op.get("parameters", [])}
        paged = "$limit" in params

        if parts == ["search"]:
            parts, name = [], "search"
        elif parts[0] == "references":
            name = parts.pop()
        elif place == "assets/availability":
            parts, name = ["assets"], "check_availability"
        elif parts[-1] in ACTIONS and len(parts) > 1:
            name = ACTIONS[parts.pop()]
        elif verb == "get":
            name = "list" if paged or place == "assets/images" else "get"
        else:
            name = {"post": "upload" if multipart else "create", "patch": "replace" if multipart else "update",
                    "delete": "delete"}[verb]

        node = self.root
        for i, part in enumerate(parts):
            node = node.children.setdefault(part, Resource(tuple(parts[:i + 1])))

        fields = []
        for p in op.get("parameters", []):
            if p["name"] in SKIPPED_PARAMS or re.match(r"^\$return_\w+_lites$", p["name"]):
                continue
            if p["in"] != "query":
                raise ValueError(f"{p['name']} is sent in {p['in']}")
            kind = self.type(p["schema"], "")
            if p["name"].endswith("_ids") and kind.kind == "string":
                kind = Type("array", item=Type("string"))
            kind.nullable = False
            fields.append(Field(p["name"], kind, p.get("required", False), first_sentences(p.get("description")), "query"))
        dynamic = False
        if body:
            source = next(iter(body.values()))["schema"]["$ref"].split("/")[-1]
            source = self.raw[source]
            dynamic = bool(source.get("x-dynamic-fields"))
            for key, value in source["properties"].items():
                if value.get("deprecated") or key in SKIPPED_PARAMS:
                    continue
                fields.append(Field(key, self.type(value, self.input_hint(parts, key), True), key in source.get("required", []),
                                    first_sentences(value.get("description")), "form" if multipart else "body"))
        names = [f.name for f in fields]
        if len(names) != len(set(names)):
            raise ValueError(f"{op['operationId']} has two fields with one name")
        fields.sort(key=lambda f: not f.required)

        content_type, answer = next(iter(op["responses"]["200"]["content"].items()))
        schema = answer["schema"]
        refs = [o["$ref"].split("/")[-1] for o in schema.get("anyOf", [schema]) if "$ref" in o]
        lites = [r for r in refs if r.endswith("LitesList")]

        def build(method_name, raw_ref=None, extra=None):
            m = Method()
            m.name, m.verb, m.path, m.retry, m.fields = method_name, verb.upper(), path, op["x-exhibitday-retry"], fields
            m.operation_id, m.summary, m.url = op["operationId"], op["summary"].strip().rstrip("."), op["externalDocs"]["url"]
            m.multipart, m.has_body, m.dynamic, m.fixed = multipart, bool(body), dynamic, extra or {}
            m.paged = paged
            m.binary = content_type != "application/json"
            m.returns, m.page_item, m.page_extras = None, None, []
            m.resource = node
            if m.binary:
                pass
            elif raw_ref is None and schema.get("type") == "array":
                m.returns = self.type(schema, "")
            else:
                props = self.raw[raw_ref]["properties"]
                # A few lists also echo what was asked for; those extras stay readable on the page itself.
                if "list_data" in props and {"list_data", "records_found"} <= set(props):
                    m.page_item = self.type(props["list_data"]["items"], "")
                    m.page_item.nullable = False
                    m.page_extras = sorted(set(props) - PAGE_FIELDS)
                elif paged:
                    raise ValueError(f"{m.operation_id} is paged but {raw_ref} is not a page")
                else:
                    m.returns = Type("ref", self.ref(raw_ref))
            if any(x.name == method_name for x in node.methods):
                raise ValueError(f"{node.path} has two methods named {method_name}")
            node.methods.append(m)
            return m

        if place == "assets/images" and verb == "get":
            images = schema["anyOf"][0]
            gallery = refs[0]
            revision = "$include_record_revision"
            fields = [f for f in fields if f.api != revision]
            m = build("list", gallery)
            m.returns = self.type(images, "")
            build("get_gallery", gallery, {revision: "true"}).summary = \
                "Retrieve an Asset's images with the revision needed to reorder them safely"
            return
        build(name, refs[0] if refs else None)
        if lites:
            flag = next(p for p in params if re.match(r"^\$return_\w+_lites$", p))
            build(name + "_lites", lites[0], {flag: "true"}).summary = op["summary"] + " (shorter records)"

    def input_hint(self, parts, key):
        return "".join(pascal(p) for p in parts) + pascal(key) + "Input"

    def resources(self):
        def walk(node):
            for child in node.children.values():
                yield child
                yield from walk(child)
        return list(walk(self.root))


def load(path):
    with open(path, encoding="utf-8") as f:
        return Api(json.load(f))


if __name__ == "__main__":
    import sys
    api = load(sys.argv[1])
    for r in [api.root] + api.resources():
        print(".".join(r.path) or "(client)", "->", ", ".join(m.name for m in r.methods))
    print(api.operations, "operations;", len(api.schemas), "types;", sum(len(r.methods) for r in [api.root] + api.resources()), "methods")
    print([s for s in api.schemas if s.endswith("Input") or "Item" in s])
