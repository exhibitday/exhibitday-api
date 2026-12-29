// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetAccessory record. */
public final class AssetAccessory {
    @JsonProperty("id") private Long id;
    @JsonProperty("optional_accessory_status_id") private Integer optionalAccessoryStatusId;
    @JsonProperty("optional_accessory_status") private String optionalAccessoryStatus;
    @JsonProperty("name") private String name;
    @JsonProperty("description") private String description;
    @JsonProperty("max_quantity") private Integer maxQuantity;
    @JsonProperty("default_quantity") private Integer defaultQuantity;
    @JsonProperty("optional_accessory_created_timestamp") private String optionalAccessoryCreatedTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getOptionalAccessoryStatusId() { return optionalAccessoryStatusId; }

    /** Can be null. */
    public String getOptionalAccessoryStatus() { return optionalAccessoryStatus; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Integer getMaxQuantity() { return maxQuantity; }

    public Integer getDefaultQuantity() { return defaultQuantity; }

    public String getOptionalAccessoryCreatedTimestamp() { return optionalAccessoryCreatedTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
