// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** EventDateGroup record. */
public final class EventDateGroup {
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("date_type_id") private Integer dateTypeId;
    @JsonProperty("date_type") private String dateType;
    @JsonProperty("dates") private List<EventDateItem> dates;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getEventId() { return eventId; }

    public Integer getDateTypeId() { return dateTypeId; }

    /** Can be null. */
    public String getDateType() { return dateType; }

    /** Can be null. */
    public List<EventDateItem> getDates() { return dates; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
