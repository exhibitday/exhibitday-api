// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TaskSectionDetail record. */
public final class TaskSectionDetail {
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("name") private String name;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("task_section_created_timestamp") private String taskSectionCreatedTimestamp;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getDisplayRank() { return displayRank; }

    /** Can be null. */
    public String getTaskSectionCreatedTimestamp() { return taskSectionCreatedTimestamp; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
