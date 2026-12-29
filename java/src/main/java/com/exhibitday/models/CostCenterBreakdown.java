// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** CostCenterBreakdown record. */
public final class CostCenterBreakdown {
    @JsonProperty("cost_center_id") private Long costCenterId;
    @JsonProperty("cost_center") private String costCenter;
    @JsonProperty("charge") private BigDecimal charge;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getCostCenterId() { return costCenterId; }

    /** Can be null. */
    public String getCostCenter() { return costCenter; }

    public BigDecimal getCharge() { return charge; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
