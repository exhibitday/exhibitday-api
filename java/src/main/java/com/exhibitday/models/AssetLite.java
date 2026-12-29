// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetLite record. */
public final class AssetLite {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("asset_status_id") private Integer assetStatusId;
    @JsonProperty("asset_status") private String assetStatus;
    @JsonProperty("name") private String name;
    @JsonProperty("current_status") private String currentStatus;
    @JsonProperty("returns_to_storage") private String returnsToStorage;
    @JsonProperty("in_progress_reservation_count") private Integer inProgressReservationCount;
    @JsonProperty("quantity_available_in_storage") private Long quantityAvailableInStorage;
    @JsonProperty("projected_future_balance") private Long projectedFutureBalance;
    @JsonProperty("current_storage_footprint") private BigDecimal currentStorageFootprint;
    @JsonProperty("projected_future_footprint") private BigDecimal projectedFutureFootprint;
    @JsonProperty("dimensions_unit") private String dimensionsUnit;
    @JsonProperty("volume_unit") private String volumeUnit;
    @JsonProperty("has_complete_dimensions") private Boolean hasCompleteDimensions;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Integer getAssetTypeId() { return assetTypeId; }

    public Integer getAssetStatusId() { return assetStatusId; }

    /** Can be null. */
    public String getAssetStatus() { return assetStatus; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getCurrentStatus() { return currentStatus; }

    /** Can be null. */
    public String getReturnsToStorage() { return returnsToStorage; }

    public Integer getInProgressReservationCount() { return inProgressReservationCount; }

    public Long getQuantityAvailableInStorage() { return quantityAvailableInStorage; }

    public Long getProjectedFutureBalance() { return projectedFutureBalance; }

    public BigDecimal getCurrentStorageFootprint() { return currentStorageFootprint; }

    public BigDecimal getProjectedFutureFootprint() { return projectedFutureFootprint; }

    /** Can be null. */
    public String getDimensionsUnit() { return dimensionsUnit; }

    /** Can be null. */
    public String getVolumeUnit() { return volumeUnit; }

    public Boolean getHasCompleteDimensions() { return hasCompleteDimensions; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
