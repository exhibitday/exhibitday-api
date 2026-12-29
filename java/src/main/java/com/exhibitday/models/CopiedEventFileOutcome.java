// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** CopiedEventFileOutcome record. */
public final class CopiedEventFileOutcome {
    @JsonProperty("kind") private String kind;
    @JsonProperty("source_record_id") private Long sourceRecordId;
    @JsonProperty("source_file_id") private Long sourceFileId;
    @JsonProperty("filename") private String filename;
    @JsonProperty("status") private String status;
    @JsonProperty("id") private Long id;
    @JsonProperty("reason") private String reason;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getKind() { return kind; }

    public Long getSourceRecordId() { return sourceRecordId; }

    public Long getSourceFileId() { return sourceFileId; }

    /** Can be null. */
    public String getFilename() { return filename; }

    /** Can be null. */
    public String getStatus() { return status; }

    /** Can be null. */
    public Long getId() { return id; }

    /** Can be null. */
    public String getReason() { return reason; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
