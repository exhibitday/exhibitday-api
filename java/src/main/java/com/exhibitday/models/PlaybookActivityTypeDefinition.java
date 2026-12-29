// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookActivityTypeDefinition record. */
public final class PlaybookActivityTypeDefinition {
    @JsonProperty("id") private Integer id;
    @JsonProperty("name") private String name;
    @JsonProperty("description") private String description;
    @JsonProperty("category_id") private Integer categoryId;
    @JsonProperty("category") private String category;
    @JsonProperty("display_rank") private Integer displayRank;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Integer getCategoryId() { return categoryId; }

    /** Can be null. */
    public String getCategory() { return category; }

    public Integer getDisplayRank() { return displayRank; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
