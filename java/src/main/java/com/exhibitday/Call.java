package com.exhibitday;

import java.util.Map;

/** One request, before it is sent. For the library's own use. */
public final class Call {
    /** Which failed calls may be repeated. */
    public enum Retry { SAFE, SAFE_WITH_IDEMPOTENCY_KEY, NOT_SAFE }

    final String method;
    final String path;
    final Retry retry;
    Map<String, Object> query = Map.of();
    Map<String, Object> body;
    Map<String, Object> form;
    String idempotencyKey;

    public Call(String method, String path, Retry retry) {
        this.method = method;
        this.path = path;
        this.retry = retry;
    }

    public Call query(Map<String, Object> values) { query = values; return this; }

    public Call body(Map<String, Object> values) { body = values; return this; }

    public Call form(Map<String, Object> values) { form = values; return this; }

    public Call idempotencyKey(String key) { idempotencyKey = key; return this; }
}
