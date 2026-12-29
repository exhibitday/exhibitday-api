// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceInfo record. */
public final class WorkspaceInfo {
    @JsonProperty("id") private Long id;
    @JsonProperty("name") private String name;
    @JsonProperty("num_events") private Integer numEvents;
    @JsonProperty("num_tasks") private Integer numTasks;
    @JsonProperty("num_assets") private Integer numAssets;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getNumEvents() { return numEvents; }

    public Integer getNumTasks() { return numTasks; }

    public Integer getNumAssets() { return numAssets; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
