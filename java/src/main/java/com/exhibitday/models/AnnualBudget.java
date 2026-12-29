// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** AnnualBudget record. */
public final class AnnualBudget {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("id") private Long id;
    @JsonProperty("budget_year") private Integer budgetYear;
    @JsonProperty("fiscal_start_date") private String fiscalStartDate;
    @JsonProperty("fiscal_end_date") private String fiscalEndDate;
    @JsonProperty("planned_num_events") private Integer plannedNumEvents;
    @JsonProperty("actual_num_events") private Long actualNumEvents;
    @JsonProperty("planned_exhibit_amount") private BigDecimal plannedExhibitAmount;
    @JsonProperty("planned_sponsorship_amount") private BigDecimal plannedSponsorshipAmount;
    @JsonProperty("allocated_event_amount") private BigDecimal allocatedEventAmount;
    @JsonProperty("actual_exhibit_amount") private BigDecimal actualExhibitAmount;
    @JsonProperty("actual_sponsorship_amount") private BigDecimal actualSponsorshipAmount;
    @JsonProperty("planned_annual_misc_amount") private BigDecimal plannedAnnualMiscAmount;
    @JsonProperty("actual_annual_misc_amount") private BigDecimal actualAnnualMiscAmount;
    @JsonProperty("total_planned_amount") private BigDecimal totalPlannedAmount;
    @JsonProperty("total_actual_amount") private BigDecimal totalActualAmount;
    @JsonProperty("variance") private BigDecimal variance;
    @JsonProperty("notes") private String notes;
    @JsonProperty("annual_budget_created_timestamp") private String annualBudgetCreatedTimestamp;
    @JsonProperty("annual_budget_last_update_timestamp") private String annualBudgetLastUpdateTimestamp;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Long getId() { return id; }

    public Integer getBudgetYear() { return budgetYear; }

    /** Can be null. */
    public String getFiscalStartDate() { return fiscalStartDate; }

    /** Can be null. */
    public String getFiscalEndDate() { return fiscalEndDate; }

    public Integer getPlannedNumEvents() { return plannedNumEvents; }

    public Long getActualNumEvents() { return actualNumEvents; }

    public BigDecimal getPlannedExhibitAmount() { return plannedExhibitAmount; }

    public BigDecimal getPlannedSponsorshipAmount() { return plannedSponsorshipAmount; }

    public BigDecimal getAllocatedEventAmount() { return allocatedEventAmount; }

    public BigDecimal getActualExhibitAmount() { return actualExhibitAmount; }

    public BigDecimal getActualSponsorshipAmount() { return actualSponsorshipAmount; }

    public BigDecimal getPlannedAnnualMiscAmount() { return plannedAnnualMiscAmount; }

    public BigDecimal getActualAnnualMiscAmount() { return actualAnnualMiscAmount; }

    public BigDecimal getTotalPlannedAmount() { return totalPlannedAmount; }

    public BigDecimal getTotalActualAmount() { return totalActualAmount; }

    public BigDecimal getVariance() { return variance; }

    /** Can be null. */
    public String getNotes() { return notes; }

    public String getAnnualBudgetCreatedTimestamp() { return annualBudgetCreatedTimestamp; }

    public String getAnnualBudgetLastUpdateTimestamp() { return annualBudgetLastUpdateTimestamp; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
