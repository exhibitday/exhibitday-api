// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** RelatedItemsLinkResult record. */
public final class RelatedItemsLinkResult {
    @JsonProperty("changed") private Boolean changed;
    @JsonProperty("list_data") private List<RelatedItemLink> listData;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Boolean getChanged() { return changed; }

    /** Can be null. */
    public List<RelatedItemLink> getListData() { return listData; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
