// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceSettingsTimezoneOption record. */
public final class WorkspaceSettingsTimezoneOption {
    @JsonProperty("id") private String id;
    @JsonProperty("name") private String name;
    @JsonProperty("utc_offset_minutes") private Integer utcOffsetMinutes;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getUtcOffsetMinutes() { return utcOffsetMinutes; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
