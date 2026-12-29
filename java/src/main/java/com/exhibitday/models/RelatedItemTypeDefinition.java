// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** RelatedItemTypeDefinition record. */
public final class RelatedItemTypeDefinition {
    @JsonProperty("id") private Integer id;
    @JsonProperty("name") private String name;
    @JsonProperty("uses_asset_type_id") private Boolean usesAssetTypeId;
    @JsonProperty("can_link_to_type_ids") private List<Integer> canLinkToTypeIds;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    public Boolean getUsesAssetTypeId() { return usesAssetTypeId; }

    /** Can be null. */
    public List<Integer> getCanLinkToTypeIds() { return canLinkToTypeIds; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
