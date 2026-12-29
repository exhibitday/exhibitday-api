import datetime
import json
from decimal import Decimal

import httpx
import pytest

from exhibitday import (APIError, BadRequestError, ConflictError, ExhibitDay, ExhibitDayConnectionError, ExhibitDayError,
                        NotFoundError, RateLimitError)


class Server:
    """Answers each call with the next prepared answer and remembers what was asked."""

    def __init__(self, *answers):
        self.answers, self.requests, self.waits = list(answers), [], []

    def __call__(self, request):
        request.read()
        self.requests.append(request)
        answer = self.answers.pop(0)
        if isinstance(answer, Exception):
            raise answer
        status, body, *headers = answer
        content = body if isinstance(body, bytes) else json.dumps(body).encode()
        return httpx.Response(status, content=content, headers=headers[0] if headers else {})

    def client(self, **options):
        client = ExhibitDay("test-key", http_client=httpx.Client(transport=httpx.MockTransport(self)), **options)
        client._transport._sleep = self.waits.append
        return client


OK = {"status_code": 200, "status": "OK", "message": "Done", "errors": []}


def test_sends_key_and_reads_record():
    server = Server((200, {"id": 5, "name": "Expo"}))
    assert server.client().events.get(5)["name"] == "Expo"
    request = server.requests[0]
    assert str(request.url) == "https://api.exhibitday.com/v1/events/info?id=5"
    assert request.headers["Authorization"] == "Bearer test-key"


def test_key_is_required_and_hidden(monkeypatch):
    monkeypatch.delenv("EXHIBITDAY_API_KEY", raising=False)
    with pytest.raises(ExhibitDayError):
        ExhibitDay()
    monkeypatch.setenv("EXHIBITDAY_API_KEY", " from-env ")
    server = Server((200, {}))
    client = ExhibitDay(http_client=httpx.Client(transport=httpx.MockTransport(server)))
    client.workspace_settings.get()
    assert server.requests[0].headers["Authorization"] == "Bearer from-env"
    assert "from-env" not in repr(client) + repr(client._transport)


def test_left_out_and_none_are_different():
    server = Server((200, OK))
    server.client().tasks.update(id=1, due_date=None, name="Carpet")
    assert json.loads(server.requests[0].content) == {"id": 1, "due_date": None, "name": "Carpet"}


def test_dates_lists_and_flags_in_queries():
    server = Server((200, {"list_data": []}))
    server.client().events.list(filter_by_start_date_greater_than_or_equal_to=datetime.date(2027, 5, 1), hydrate_tasks=True, limit=2)
    query = server.requests[0].url.params
    assert query["filter_by_start_date_greater_than_or_equal_to"] == "2027-05-01"
    assert query["hydrate_tasks"] == "true" and query["$limit"] == "2"
    assert "$offset" not in query


def test_custom_fields_on_assets():
    server = Server((200, {"id": 1}))
    server.client().assets.update(id=1, custom_fields={77: "Blue"})
    assert json.loads(server.requests[0].content) == {"id": 1, "custom_77": "Blue"}


def test_list_all_reads_every_page_and_stops():
    server = Server((200, {"has_more": True, "list_data": [{"id": 1}, {"id": 2}]}), (200, {"has_more": False, "list_data": [{"id": 3}]}))
    assert [t["id"] for t in server.client().tasks.list_all(page_size=2)] == [1, 2, 3]
    assert [r.url.params["$offset"] for r in server.requests] == ["0", "2"]
    server = Server((200, {"has_more": True, "list_data": []}))
    assert list(server.client().tasks.list_all()) == []


def test_create_repeats_with_the_same_key():
    server = Server((503, {}), httpx.ReadTimeout("slow"), (200, {"id": 9}))
    assert server.client().tasks.create(name="Carpet")["id"] == 9
    assert len({r.headers["Idempotency-Key"] for r in server.requests}) == 1
    server = Server((200, {"id": 9}))
    server.client().tasks.create(name="Carpet", idempotency_key="mine")
    assert server.requests[0].headers["Idempotency-Key"] == "mine"


def test_key_in_use_is_repeated_but_other_conflicts_are_not():
    server = Server((409, {"error_code": "idempotency_key_in_use"}), (200, {"id": 9}))
    assert server.client().tasks.create(name="Carpet")["id"] == 9
    server = Server((409, {"error_code": "record_changed", "message": "Changed"}))
    with pytest.raises(ConflictError) as caught:
        server.client().events.dates.update(event_id=1, date_type_id=1)
    assert caught.value.error_code == "record_changed" and len(server.requests) == 1


def test_unsafe_changes_are_never_repeated_after_a_failure():
    for answer in ((500, {}), httpx.ReadTimeout("slow")):
        server = Server(answer)
        with pytest.raises((APIError, ExhibitDayConnectionError)):
            server.client().tasks.update(id=1, name="x")
        assert len(server.requests) == 1


def test_rate_limit_waits_as_told():
    server = Server((429, {}, {"Retry-After": "3"}), (200, OK))
    server.client().tasks.update(id=1, name="x")
    assert len(server.requests) == 2 and server.waits[0] >= 3
    server = Server((429, {}, {"Retry-After": "3600"}))
    with pytest.raises(RateLimitError) as caught:
        server.client().tasks.get(1)
    assert caught.value.retry_after == 3600 and len(server.requests) == 1


def test_gives_up_after_max_retries():
    server = Server(*[(500, b"<html>oops</html>")] * 3)
    with pytest.raises(APIError) as caught:
        server.client().tasks.get(1)
    assert caught.value.status_code == 500 and len(server.requests) == 3


def test_error_details():
    server = Server((404, {"message": "Task not found.", "error_code": "not_found", "errors": ["Task not found."]}, {"X-Request-Id": "abc"}))
    with pytest.raises(NotFoundError) as caught:
        server.client().tasks.get(1)
    assert str(caught.value) == "404 not_found: Task not found. (request abc)"


def test_redirects_are_not_followed():
    server = Server((302, b"", {"Location": "https://elsewhere.example/"}))
    with pytest.raises(APIError):
        server.client().tasks.get(1)
    assert len(server.requests) == 1


def test_upload_and_download(tmp_path):
    server = Server((200, {"id": 1}), (200, b"%PDF", {"Content-Disposition": "attachment; filename=\"x.pdf\"; filename*=UTF-8''..%2FCaf%C3%A9.pdf", "Content-Type": "application/pdf"}))
    client = server.client()
    path = tmp_path / "plan.pdf"
    path.write_bytes(b"data")
    client.events.attachments.upload(event_id=1, file=path, description="Floor plan")
    body = server.requests[0].content
    assert b'name="file"; filename="plan.pdf"' in body and b"Floor plan" in body
    assert server.requests[0].headers["Content-Type"].startswith("multipart/form-data")
    file = client.events.attachments.download(1)
    assert file.filename == "Café.pdf"
    assert file.save(tmp_path / "out.pdf").read_bytes() == b"%PDF"
    with pytest.raises(TypeError):
        client.events.attachments.upload(event_id=1, file=open(path), description="x")  # type: ignore[arg-type]


def test_bad_request():
    server = Server((400, {"error_code": "invalid_request", "error_params": ["name"], "message": "Bad"}))
    with pytest.raises(BadRequestError) as caught:
        server.client().tasks.create(name="")
    assert caught.value.error_params == ["name"]


def test_several_files_in_one_call():
    server = Server((200, {"list_data": []}), (200, {"list_data": []}))
    client = server.client()
    client.tasks.attachments.upload(task_id=1, file=[("one.txt", b"1"), ("two.txt", b"2")])
    assert b'filename="one.txt"' in server.requests[0].content and b'filename="two.txt"' in server.requests[0].content
    client.tasks.attachments.upload(task_id=1, file=("one.txt", b"1"))
    assert server.requests[1].content.count(b"filename=") == 1


def test_decimal_amounts():
    server = Server((200, {"id": 1}))
    server.client().events.giveaways.update(id=1, cost=Decimal("12.50"))
    assert json.loads(server.requests[0].content) == {"id": 1, "cost": 12.5}
