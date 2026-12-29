// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TravelReservationTypeDefinition record. */
public final class TravelReservationTypeDefinition {
    @JsonProperty("id") private Integer id;
    @JsonProperty("name") private String name;
    @JsonProperty("group_id") private Integer groupId;
    @JsonProperty("group") private String group;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getGroupId() { return groupId; }

    /** Can be null. */
    public String getGroup() { return group; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
