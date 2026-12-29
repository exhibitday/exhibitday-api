// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** EventCost record. */
public final class EventCost {
    @JsonProperty("id") private Long id;
    @JsonProperty("cost_type_id") private Integer costTypeId;
    @JsonProperty("cost_type") private String costType;
    @JsonProperty("cost_subtype") private String costSubtype;
    @JsonProperty("details") private String details;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("amount") private BigDecimal amount;
    @JsonProperty("amount_cost_center_breakdown") private List<CostCenterBreakdown> amountCostCenterBreakdown;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("next_partial_payment_due_date") private String nextPartialPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("event") private EventReference event;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getCostTypeId() { return costTypeId; }

    /** Can be null. */
    public String getCostType() { return costType; }

    /** Can be null. */
    public String getCostSubtype() { return costSubtype; }

    /** Can be null. */
    public String getDetails() { return details; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    public BigDecimal getAmount() { return amount; }

    /** Can be null. */
    public List<CostCenterBreakdown> getAmountCostCenterBreakdown() { return amountCostCenterBreakdown; }

    /** Can be null. */
    public String getPaymentDueDate() { return paymentDueDate; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

    /** Can be null. */
    public String getNextPaymentDueDate() { return nextPaymentDueDate; }

    /** Can be null. */
    public String getNextPartialPaymentDueDate() { return nextPartialPaymentDueDate; }

    /** Can be null. */
    public String getPaymentNotes() { return paymentNotes; }

    /** Can be null. */
    public EventReference getEvent() { return event; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
