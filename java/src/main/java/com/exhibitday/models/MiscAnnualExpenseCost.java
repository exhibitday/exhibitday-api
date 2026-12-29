// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** MiscAnnualExpenseCost record. */
public final class MiscAnnualExpenseCost {
    @JsonProperty("id") private Long id;
    @JsonProperty("budget_year") private Integer budgetYear;
    @JsonProperty("description") private String description;
    @JsonProperty("planned_amount") private BigDecimal plannedAmount;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("actual_amount") private BigDecimal actualAmount;
    @JsonProperty("actual_amount_cost_center_breakdown") private List<CostCenterBreakdown> actualAmountCostCenterBreakdown;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getBudgetYear() { return budgetYear; }

    /** Can be null. */
    public String getDescription() { return description; }

    public BigDecimal getPlannedAmount() { return plannedAmount; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    public BigDecimal getActualAmount() { return actualAmount; }

    /** Can be null. */
    public List<CostCenterBreakdown> getActualAmountCostCenterBreakdown() { return actualAmountCostCenterBreakdown; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
