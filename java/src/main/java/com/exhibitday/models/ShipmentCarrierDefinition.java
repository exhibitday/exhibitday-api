// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** ShipmentCarrierDefinition record. */
public final class ShipmentCarrierDefinition {
    @JsonProperty("id") private Integer id;
    @JsonProperty("name") private String name;
    @JsonProperty("display_name") private String displayName;
    @JsonProperty("is_active") private Boolean isActive;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("allows_carrier_name") private Boolean allowsCarrierName;
    @JsonProperty("carrier_name_max_length") private Integer carrierNameMaxLength;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDisplayName() { return displayName; }

    public Boolean getIsActive() { return isActive; }

    public Integer getDisplayRank() { return displayRank; }

    public Boolean getAllowsCarrierName() { return allowsCarrierName; }

    /** Can be null. */
    public Integer getCarrierNameMaxLength() { return carrierNameMaxLength; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
