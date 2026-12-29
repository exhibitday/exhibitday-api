package com.exhibitday;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** The API answered with an error. Decide what to do from {@link #getErrorCode()}; message text can change. */
public class ApiException extends ExhibitDayException {
    private static final long serialVersionUID = 1L;

    private final int statusCode;
    private final String errorCode;
    private final ArrayList<String> errors;
    private final ArrayList<String> errorParams;
    private final String requestId;
    private final Duration retryAfter;
    private final String body;

    ApiException(Details d) {
        super(d.text());
        statusCode = d.statusCode;
        errorCode = d.errorCode;
        errors = d.errors;
        errorParams = d.errorParams;
        requestId = d.requestId;
        retryAfter = d.retryAfter;
        body = d.body;
    }

    public int getStatusCode() { return statusCode; }

    /** What kind of error this is, or null. */
    public String getErrorCode() { return errorCode; }

    public List<String> getErrors() { return Collections.unmodifiableList(errors); }

    public List<String> getErrorParams() { return Collections.unmodifiableList(errorParams); }

    /** Quote this when you contact support. */
    public String getRequestId() { return requestId; }

    /** How long to wait before trying again, or null when the API does not say. */
    public Duration getRetryAfter() { return retryAfter; }

    /** The answer as it was received. */
    public String getBody() { return body; }

    /** 400: something in the request is missing, invalid or not allowed. */
    public static final class BadRequest extends ApiException {
        private static final long serialVersionUID = 1L;
        BadRequest(Details d) { super(d); }
    }

    /** 401: the API key is missing or not valid. */
    public static final class Authentication extends ApiException {
        private static final long serialVersionUID = 1L;
        Authentication(Details d) { super(d); }
    }

    /** 404: the record does not exist in this workspace. */
    public static final class NotFound extends ApiException {
        private static final long serialVersionUID = 1L;
        NotFound(Details d) { super(d); }
    }

    /** 409: the record changed, or an earlier request with the same idempotency key is unresolved. */
    public static final class Conflict extends ApiException {
        private static final long serialVersionUID = 1L;
        Conflict(Details d) { super(d); }
    }

    /** 429: too many calls. Wait for {@link #getRetryAfter()}. */
    public static final class RateLimit extends ApiException {
        private static final long serialVersionUID = 1L;
        RateLimit(Details d) { super(d); }
    }

    /** 5xx: something went wrong at ExhibitDay. */
    public static final class Server extends ApiException {
        private static final long serialVersionUID = 1L;
        Server(Details d) { super(d); }
    }

    static final class Details {
        final int statusCode;
        final String body;
        final Duration retryAfter;
        final ArrayList<String> errors = new ArrayList<>();
        final ArrayList<String> errorParams = new ArrayList<>();
        String errorCode;
        String message;
        String requestId;

        Details(int statusCode, String body, String requestId, Duration retryAfter) {
            this.statusCode = statusCode;
            this.body = body;
            this.requestId = requestId;
            this.retryAfter = retryAfter;
            try {
                JsonNode json = Transport.JSON.readTree(body);
                if (json != null && json.isObject()) {
                    errorCode = text(json, "error_code");
                    message = text(json, "message");
                    if (requestId == null) this.requestId = text(json, "request_id");
                    json.path("errors").forEach(e -> errors.add(e.asText()));
                    json.path("error_params").forEach(e -> errorParams.add(e.asText()));
                }
            } catch (JsonProcessingException notJson) {
                // The body keeps the text.
            }
        }

        private static String text(JsonNode json, String name) {
            JsonNode value = json.get(name);
            return value != null && value.isTextual() && !value.textValue().isEmpty() ? value.textValue() : null;
        }

        String text() {
            return statusCode + (errorCode == null ? "" : " " + errorCode) + ": "
                + (message == null ? "The API answered with HTTP " + statusCode + "." : message)
                + (requestId == null ? "" : " (request " + requestId + ")");
        }

        ApiException toException() {
            switch (statusCode) {
                case 400: return new BadRequest(this);
                case 401: return new Authentication(this);
                case 404: return new NotFound(this);
                case 409: return new Conflict(this);
                case 429: return new RateLimit(this);
                default: return statusCode >= 500 ? new Server(this) : new ApiException(this);
            }
        }
    }
}
