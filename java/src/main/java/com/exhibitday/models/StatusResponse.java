// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** StatusResponse record. */
public final class StatusResponse {
    @JsonProperty("status_code") private Integer statusCode;
    @JsonProperty("status") private String status;
    @JsonProperty("message") private String message;
    @JsonProperty("error_code") private String errorCode;
    @JsonProperty("errors") private List<String> errors;
    @JsonProperty("error_params") private List<String> errorParams;
    @JsonProperty("warnings") private List<String> warnings;
    @JsonProperty("request_id") private String requestId;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getStatusCode() { return statusCode; }

    /** Can be null. */
    public String getStatus() { return status; }

    /** Can be null. */
    public String getMessage() { return message; }

    /** Errors only: what kind of error this is. invalid_request (400): A parameter is missing or has an invalid value (error_params names it when the API can tell). Can be null. */
    public String getErrorCode() { return errorCode; }

    /** Can be null. */
    public List<String> getErrors() { return errors; }

    /** Errors only: the request parameters the errors refer to ([] when the API cannot tell). Can be null. */
    public List<String> getErrorParams() { return errorParams; }

    /** Warnings for unknown, unsupported, ignored or defaulted parameters, and for empty values sent on an update (on a create, an empty value means no value). Warnings can also report attachments that could not be copied to an inventory return. A successful response can include warnings Can be null. */
    public List<String> getWarnings() { return warnings; }

    /** Errors only: this request's id, also in the X-Request-Id header. Quote it when you contact support. Can be null. */
    public String getRequestId() { return requestId; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
