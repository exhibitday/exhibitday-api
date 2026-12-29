// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** TaskImportResult record. */
public final class TaskImportResult {
    @JsonProperty("source_event_id") private Long sourceEventId;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("tasks_copied") private Integer tasksCopied;
    @JsonProperty("tasks") private List<ImportedTaskReference> tasks;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getSourceEventId() { return sourceEventId; }

    public Long getEventId() { return eventId; }

    public Integer getTasksCopied() { return tasksCopied; }

    /** Can be null. */
    public List<ImportedTaskReference> getTasks() { return tasks; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
