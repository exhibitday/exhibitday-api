// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetReservationAccessory record. */
public final class AssetReservationAccessory {
    @JsonProperty("id") private Long id;
    @JsonProperty("optional_accessory_id") private Long optionalAccessoryId;
    @JsonProperty("name") private String name;
    @JsonProperty("quantity") private Integer quantity;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getOptionalAccessoryId() { return optionalAccessoryId; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getQuantity() { return quantity; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
