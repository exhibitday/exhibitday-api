// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceMediaFields record. */
public final class BoothServiceMediaFields {
    @JsonProperty("coverage_type_id") private Long coverageTypeId;
    @JsonProperty("coverage_scope_requirements") private String coverageScopeRequirements;
    @JsonProperty("shot_list_key_moments") private String shotListKeyMoments;
    @JsonProperty("estimated_coverage_hours") private BigDecimal estimatedCoverageHours;
    @JsonProperty("deliverables") private String deliverables;
    @JsonProperty("editing_post_production_requirements") private String editingPostProductionRequirements;
    @JsonProperty("delivery_format_resolution") private String deliveryFormatResolution;
    @JsonProperty("delivery_due_date") private String deliveryDueDate;
    @JsonProperty("usage_licensing_requirements") private String usageLicensingRequirements;
    @JsonProperty("special_instructions") private String specialInstructions;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getCoverageTypeId() { return coverageTypeId; }

    /** Can be null. */
    public String getCoverageScopeRequirements() { return coverageScopeRequirements; }

    /** Can be null. */
    public String getShotListKeyMoments() { return shotListKeyMoments; }

    /** Can be null. */
    public BigDecimal getEstimatedCoverageHours() { return estimatedCoverageHours; }

    /** Can be null. */
    public String getDeliverables() { return deliverables; }

    /** Can be null. */
    public String getEditingPostProductionRequirements() { return editingPostProductionRequirements; }

    /** Can be null. */
    public String getDeliveryFormatResolution() { return deliveryFormatResolution; }

    /** Can be null. */
    public String getDeliveryDueDate() { return deliveryDueDate; }

    /** Can be null. */
    public String getUsageLicensingRequirements() { return usageLicensingRequirements; }

    /** Can be null. */
    public String getSpecialInstructions() { return specialInstructions; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
