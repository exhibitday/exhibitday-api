// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** EventDateItem record. */
public final class EventDateItem {
    @JsonProperty("date") private String date;
    @JsonProperty("start_time") private String startTime;
    @JsonProperty("end_time") private String endTime;
    @JsonProperty("timezone") private String timezone;
    @JsonProperty("description") private String description;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getDate() { return date; }

    /** Can be null. */
    public String getStartTime() { return startTime; }

    /** Can be null. */
    public String getEndTime() { return endTime; }

    /** Can be null. */
    public String getTimezone() { return timezone; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
