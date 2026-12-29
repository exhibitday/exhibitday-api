// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Cost record. */
public final class Cost {
    @JsonProperty("amount") private BigDecimal amount;
    @JsonProperty("cost_center_breakdown") private List<CostCenterBreakdown> costCenterBreakdown;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public BigDecimal getAmount() { return amount; }

    /** Can be null. */
    public List<CostCenterBreakdown> getCostCenterBreakdown() { return costCenterBreakdown; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
