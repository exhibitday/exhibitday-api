// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** RelatedItemLink record. */
public final class RelatedItemLink {
    @JsonProperty("id") private Long id;
    @JsonProperty("related_item_id") private Long relatedItemId;
    @JsonProperty("related_item_exhibitday_url") private String relatedItemExhibitdayUrl;
    @JsonProperty("related_item_type_id") private Integer relatedItemTypeId;
    @JsonProperty("related_item_type") private String relatedItemType;
    @JsonProperty("related_item_asset_type_id") private Integer relatedItemAssetTypeId;
    @JsonProperty("related_item_name") private String relatedItemName;
    @JsonProperty("related_item_created_timestamp") private String relatedItemCreatedTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getRelatedItemId() { return relatedItemId; }

    /** Can be null. */
    public String getRelatedItemExhibitdayUrl() { return relatedItemExhibitdayUrl; }

    public Integer getRelatedItemTypeId() { return relatedItemTypeId; }

    /** Can be null. */
    public String getRelatedItemType() { return relatedItemType; }

    /** Can be null. */
    public Integer getRelatedItemAssetTypeId() { return relatedItemAssetTypeId; }

    /** Can be null. */
    public String getRelatedItemName() { return relatedItemName; }

    public String getRelatedItemCreatedTimestamp() { return relatedItemCreatedTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
