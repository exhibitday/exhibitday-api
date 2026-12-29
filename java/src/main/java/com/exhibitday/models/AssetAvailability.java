// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** AssetAvailability record. */
public final class AssetAvailability {
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("is_advisory") private Boolean isAdvisory;
    @JsonProperty("is_asset_owned_by_this_workspace") private Boolean isAssetOwnedByThisWorkspace;
    @JsonProperty("start_date") private String startDate;
    @JsonProperty("end_date") private String endDate;
    @JsonProperty("as_of_date") private String asOfDate;
    @JsonProperty("asset_reservation_policy_id") private Integer assetReservationPolicyId;
    @JsonProperty("is_available_under_reservation_policy") private Boolean isAvailableUnderReservationPolicy;
    @JsonProperty("overlapping_reservation_count") private Long overlappingReservationCount;
    @JsonProperty("policy_conflict_count") private Long policyConflictCount;
    @JsonProperty("is_requested_period_unchanged") private Boolean isRequestedPeriodUnchanged;
    @JsonProperty("quantity_available_in_storage") private Integer quantityAvailableInStorage;
    @JsonProperty("projected_future_balance") private Integer projectedFutureBalance;
    @JsonProperty("storage_locations") private List<AssetAvailabilityStorageLocation> storageLocations;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getAssetId() { return assetId; }

    public Integer getAssetTypeId() { return assetTypeId; }

    public Boolean getIsAdvisory() { return isAdvisory; }

    public Boolean getIsAssetOwnedByThisWorkspace() { return isAssetOwnedByThisWorkspace; }

    /** Can be null. */
    public String getStartDate() { return startDate; }

    /** Can be null. */
    public String getEndDate() { return endDate; }

    /** Can be null. */
    public String getAsOfDate() { return asOfDate; }

    /** Can be null. */
    public Integer getAssetReservationPolicyId() { return assetReservationPolicyId; }

    /** Can be null. */
    public Boolean getIsAvailableUnderReservationPolicy() { return isAvailableUnderReservationPolicy; }

    /** Can be null. */
    public Long getOverlappingReservationCount() { return overlappingReservationCount; }

    /** Can be null. */
    public Long getPolicyConflictCount() { return policyConflictCount; }

    /** Can be null. */
    public Boolean getIsRequestedPeriodUnchanged() { return isRequestedPeriodUnchanged; }

    /** Can be null. */
    public Integer getQuantityAvailableInStorage() { return quantityAvailableInStorage; }

    /** Can be null. */
    public Integer getProjectedFutureBalance() { return projectedFutureBalance; }

    /** Can be null. */
    public List<AssetAvailabilityStorageLocation> getStorageLocations() { return storageLocations; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
