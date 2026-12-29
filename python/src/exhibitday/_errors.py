from __future__ import annotations

from typing import Any, List, Optional


class ExhibitDayError(Exception):
    """Base class for every error this library raises."""


class ExhibitDayConnectionError(ExhibitDayError):
    """The API could not be reached, or the answer did not arrive in time.

    After a change (create, update or delete), check the record before sending it again:
    the change may have been made.
    """


class APIError(ExhibitDayError):
    """The API answered with an error. Decide what to do from `error_code`; message text can change."""

    def __init__(self, status_code: int, body: Any, request_id: Optional[str] = None,
                 retry_after: Optional[float] = None) -> None:
        details = body if isinstance(body, dict) else {}
        self.status_code = status_code
        self.error_code: Optional[str] = details.get("error_code")
        self.errors: List[str] = details.get("errors") or []
        self.error_params: List[str] = details.get("error_params") or []
        self.request_id: Optional[str] = request_id or details.get("request_id")
        self.retry_after = retry_after
        self.body = body
        self.message: str = details.get("message") or f"The API answered with HTTP {status_code}."
        text = f"{status_code} {self.error_code}: {self.message}" if self.error_code else f"{status_code}: {self.message}"
        super().__init__(f"{text} (request {self.request_id})" if self.request_id else text)


class BadRequestError(APIError):
    """400: something in the request is missing, invalid or not allowed."""


class AuthenticationError(APIError):
    """401: the API key is missing or not valid."""


class NotFoundError(APIError):
    """404: the record does not exist in this workspace."""


class ConflictError(APIError):
    """409: the record changed, or an earlier request with the same idempotency key is unresolved."""


class RateLimitError(APIError):
    """429: too many calls. `retry_after` is the number of seconds to wait."""


class ServerError(APIError):
    """5xx: something went wrong at ExhibitDay."""


def error_for(status_code: int, body: Any, request_id: Optional[str], retry_after: Optional[float]) -> APIError:
    kinds = {400: BadRequestError, 401: AuthenticationError, 404: NotFoundError, 409: ConflictError, 429: RateLimitError}
    kind = kinds.get(status_code, ServerError if status_code >= 500 else APIError)
    return kind(status_code, body, request_id, retry_after)
