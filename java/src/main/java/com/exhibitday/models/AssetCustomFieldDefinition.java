// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** AssetCustomFieldDefinition record. */
public final class AssetCustomFieldDefinition {
    @JsonProperty("id") private Long id;
    @JsonProperty("field_type_id") private Integer fieldTypeId;
    @JsonProperty("field_type") private String fieldType;
    @JsonProperty("name") private String name;
    @JsonProperty("is_multi_line") private Boolean isMultiLine;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("options") private List<String> options;
    @JsonProperty("is_hidden") private Boolean isHidden;
    @JsonProperty("is_filterable") private Boolean isFilterable;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getFieldTypeId() { return fieldTypeId; }

    /** Can be null. */
    public String getFieldType() { return fieldType; }

    /** Can be null. */
    public String getName() { return name; }

    public Boolean getIsMultiLine() { return isMultiLine; }

    public Integer getDisplayRank() { return displayRank; }

    /** Can be null. */
    public List<String> getOptions() { return options; }

    public Boolean getIsHidden() { return isHidden; }

    public Boolean getIsFilterable() { return isFilterable; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
