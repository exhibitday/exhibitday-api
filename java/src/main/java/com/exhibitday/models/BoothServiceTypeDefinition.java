// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceTypeDefinition record. */
public final class BoothServiceTypeDefinition {
    @JsonProperty("id") private Integer id;
    @JsonProperty("name") private String name;
    @JsonProperty("description") private String description;
    @JsonProperty("details_tab_name") private String detailsTabName;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public String getDetailsTabName() { return detailsTabName; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
