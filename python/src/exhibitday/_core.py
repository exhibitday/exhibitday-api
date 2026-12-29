from __future__ import annotations

import datetime
import decimal
import json
import mimetypes
import os
import random
import re
import time
import uuid
from pathlib import Path
from typing import IO, Any, Callable, Dict, Generic, Iterator, List, Mapping, Optional, Tuple, TypeVar, Union
from urllib.parse import unquote

import httpx

from ._errors import ExhibitDayConnectionError, ExhibitDayError, error_for
from ._version import __version__

T = TypeVar("T")

DEFAULT_BASE_URL = "https://api.exhibitday.com"
MAX_WAIT = 60.0


class NotGiven:
    """Marks an option you left out. None is different: it clears a saved value."""

    def __bool__(self) -> bool:
        return False

    def __repr__(self) -> str:
        return "NOT_GIVEN"


NOT_GIVEN = NotGiven()

Date = Union[str, datetime.date]
FileInput = Union[Path, IO[bytes], Tuple[str, bytes]]
"""A pathlib.Path, a file opened in binary mode, or a (file name, bytes) pair."""


class Page(Generic[T]):
    """One page of results. Loop over it to read its records."""

    def __init__(self, raw: Dict[str, Any]) -> None:
        self.raw = raw
        self.list_data: List[T] = raw.get("list_data") or []

    @property
    def records_found(self) -> int:
        """How many records are on this page."""
        return self.raw.get("records_found", len(self.list_data))

    @property
    def total_records(self) -> Optional[int]:
        """How many records match in all, when the API says."""
        return self.raw.get("total_records")

    @property
    def has_more(self) -> bool:
        """Whether there are more records after this page."""
        return bool(self.raw.get("has_more"))

    def __iter__(self) -> Iterator[T]:
        return iter(self.list_data)

    def __len__(self) -> int:
        return len(self.list_data)

    def __repr__(self) -> str:
        return f"<Page records_found={self.records_found} total_records={self.total_records} has_more={self.has_more}>"


class DownloadedFile:
    """A file from ExhibitDay."""

    def __init__(self, content: bytes, filename: Optional[str], content_type: Optional[str]) -> None:
        self.content = content
        self.filename = filename
        self.content_type = content_type

    def save(self, path: Union[str, Path]) -> Path:
        """Write the file to `path` and return that path."""
        target = Path(path)
        target.write_bytes(self.content)
        return target

    def __repr__(self) -> str:
        return f"<DownloadedFile {self.filename!r} {len(self.content)} bytes>"


def _plain(value: Any) -> Any:
    if isinstance(value, datetime.datetime):
        return value.isoformat()
    if isinstance(value, datetime.date):
        return value.isoformat()
    if isinstance(value, decimal.Decimal):
        return float(value)
    if isinstance(value, Mapping):
        return {k: _plain(v) for k, v in value.items()}
    if isinstance(value, (list, tuple, set)):
        return [_plain(v) for v in value]
    return value


def _text(value: Any) -> str:
    """How a value is written in a query string or a form."""
    value = _plain(value)
    if value is None:
        return ""
    if isinstance(value, bool):
        return "true" if value else "false"
    if isinstance(value, (list, dict)):
        return json.dumps(value)
    return str(value)


def _files(value: Any) -> List[Any]:
    """One file or several. A (file name, bytes) pair is one file."""
    if isinstance(value, (list, tuple)) and not (isinstance(value, tuple) and len(value) == 2 and isinstance(value[0], str)):
        return list(value)
    return [value]


def _read_file(value: Any) -> Tuple[str, bytes, str]:
    if isinstance(value, Path):
        name, content = value.name, value.read_bytes()
    elif isinstance(value, tuple):
        name, content = str(value[0]), bytes(value[1])
    elif hasattr(value, "read"):
        content = value.read()
        if not isinstance(content, bytes):
            raise TypeError("Open the file in binary mode, for example open(path, 'rb').")
        name = os.path.basename(str(getattr(value, "name", "") or "file"))
    else:
        raise TypeError("A file must be a pathlib.Path, a file opened in binary mode, or a (file name, bytes) pair.")
    return name, content, mimetypes.guess_type(name)[0] or "application/octet-stream"


def _filename(header: Optional[str]) -> Optional[str]:
    if not header:
        return None
    match = re.search(r"filename\*\s*=\s*(?:UTF-8|utf-8)''([^;]+)", header)
    if match:
        name = unquote(match.group(1))
    else:
        match = re.search(r'filename\s*=\s*(?:"((?:[^"\\]|\\.)*)"|([^;]+))', header)
        if not match:
            return None
        name = re.sub(r"\\(.)", r"\1", match.group(1)) if match.group(1) is not None else match.group(2)
    return re.split(r"[/\\]", name.strip())[-1] or None


def _retry_after(response: httpx.Response) -> Optional[float]:
    try:
        return max(0.0, float(response.headers["Retry-After"]))
    except (KeyError, ValueError):
        return None


class Transport:
    """Sends requests: adds the key, waits when asked to, and retries only what is safe to repeat."""

    def __init__(self, api_key: Optional[str], base_url: str, timeout: float, max_retries: int,
                 http_client: Optional[httpx.Client]) -> None:
        key = api_key if api_key is not None else os.environ.get("EXHIBITDAY_API_KEY", "")
        if not key.strip():
            raise ExhibitDayError("Pass api_key, or set the EXHIBITDAY_API_KEY environment variable.")
        self._key = key.strip()
        self.base_url = base_url.rstrip("/")
        self.timeout = timeout
        self.max_retries = max_retries
        self._owns_client = http_client is None
        self._http = http_client or httpx.Client()
        self._sleep: Callable[[float], None] = time.sleep

    def close(self) -> None:
        if self._owns_client:
            self._http.close()

    def request(self, method: str, path: str, *, retry: str, query: Optional[Dict[str, Any]] = None,
                body: Optional[Dict[str, Any]] = None, form: Optional[Dict[str, Any]] = None,
                idempotency_key: Optional[str] = None, binary: bool = False) -> Any:
        params = {k: _text(v) for k, v in (query or {}).items() if v is not NOT_GIVEN}
        headers = {
            "Authorization": f"Bearer {self._key}",
            "User-Agent": f"exhibitday-python/{__version__}",
            "Accept": "*/*" if binary else "application/json",
        }
        # The key is chosen once, so every retry of this call repeats the same request.
        if retry == "safe_with_idempotency_key":
            headers["Idempotency-Key"] = idempotency_key or str(uuid.uuid4())
        arguments: Dict[str, Any] = {}
        if body is not None:
            arguments["content"] = json.dumps(
                {k: _plain(v) for k, v in body.items() if v is not NOT_GIVEN}, allow_nan=False).encode("utf-8")
            headers["Content-Type"] = "application/json"
        elif form is not None:
            # Plain fields go in as parts too, so the request is multipart even without a file.
            arguments["files"] = [
                part for k, v in form.items() if v is not NOT_GIVEN
                for part in ([(k, _read_file(f)) for f in _files(v)] if k == "file" else [(k, (None, _text(v).encode("utf-8")))])]
        repeatable = retry != "not_safe"
        attempt = 0
        while True:
            try:
                response = self._http.request(method, self.base_url + path, params=params, headers=headers,
                                              timeout=self.timeout, follow_redirects=False, **arguments)
            except httpx.RequestError as error:
                if repeatable and attempt < self.max_retries:
                    self._wait(attempt, None)
                    attempt += 1
                    continue
                raise ExhibitDayConnectionError(
                    f"No answer from ExhibitDay for {method} {path}: {type(error).__name__}") from error
            if 200 <= response.status_code < 300:
                return self._result(response, binary)
            details = _json_or_text(response)
            wait = _retry_after(response)
            if attempt < self.max_retries and self._may_retry(response.status_code, details, repeatable) \
                    and (wait is None or wait <= MAX_WAIT):
                self._wait(attempt, wait)
                attempt += 1
                continue
            raise error_for(response.status_code, details, response.headers.get("X-Request-Id"), wait)

    @staticmethod
    def _may_retry(status: int, details: Any, repeatable: bool) -> bool:
        if status == 429:
            return True  # Refused before any work was done.
        if not repeatable:
            return False
        if status == 409:
            return isinstance(details, dict) and details.get("error_code") == "idempotency_key_in_use"
        return status in (500, 502, 503, 504)

    def _wait(self, attempt: int, retry_after: Optional[float]) -> None:
        backoff = min(8.0, 0.5 * 2 ** attempt)
        self._sleep((retry_after or 0) + backoff * random.uniform(0.5, 1.0))

    @staticmethod
    def _result(response: httpx.Response, binary: bool) -> Any:
        if binary:
            return DownloadedFile(response.content, _filename(response.headers.get("Content-Disposition")),
                                  response.headers.get("Content-Type"))
        try:
            return response.json()
        except ValueError as error:
            raise ExhibitDayError("The API sent an answer that is not valid JSON.") from error


def _json_or_text(response: httpx.Response) -> Any:
    try:
        return response.json()
    except ValueError:
        return response.text


def pages(fetch: Callable[[int], Page[T]], start: int) -> Iterator[T]:
    """Read page after page until the API says there are no more."""
    offset = start
    while True:
        page = fetch(offset)
        yield from page
        if not page.has_more or not len(page):
            return
        offset += len(page)
