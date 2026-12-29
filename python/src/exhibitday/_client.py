from __future__ import annotations

from typing import Any, Optional

import httpx

from ._core import DEFAULT_BASE_URL, Transport
from ._resources import RootResource


class ExhibitDay(RootResource):
    """The ExhibitDay API client.

    Args:
        api_key: Your workspace's API key. Left out, it is read from EXHIBITDAY_API_KEY.
        timeout: Seconds to wait for each part of an answer.
        max_retries: How many times to repeat a call that failed and is safe to repeat.
        base_url: Only for testing against another address.
        http_client: Your own httpx.Client, for example to use a proxy.
    """

    def __init__(self, api_key: Optional[str] = None, *, timeout: float = 60.0, max_retries: int = 2,
                 base_url: str = DEFAULT_BASE_URL, http_client: Optional[httpx.Client] = None) -> None:
        super().__init__(Transport(api_key, base_url, timeout, max_retries, http_client))

    def close(self) -> None:
        """Close the connections this client opened."""
        self._transport.close()

    def __enter__(self) -> "ExhibitDay":
        return self

    def __exit__(self, *_: Any) -> None:
        self.close()
