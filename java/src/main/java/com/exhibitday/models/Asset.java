// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Asset record. */
public final class Asset {
    @JsonProperty("workspace_id") private Long workspaceId;
    @JsonProperty("id") private Long id;
    @JsonProperty("asset_reservation_policy_id") private Integer assetReservationPolicyId;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("internal_identifier") private String internalIdentifier;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("make_or_model") private String makeOrModel;
    @JsonProperty("asset_status_id") private Integer assetStatusId;
    @JsonProperty("asset_status") private String assetStatus;
    @JsonProperty("description") private String description;
    @JsonProperty("name") private String name;
    @JsonProperty("default_storage_location_id") private Long defaultStorageLocationId;
    @JsonProperty("current_status") private String currentStatus;
    @JsonProperty("storage_location_name") private String storageLocationName;
    @JsonProperty("returns_to_storage") private String returnsToStorage;
    @JsonProperty("storage_location_address_display_name") private String storageLocationAddressDisplayName;
    @JsonProperty("storage_area") private String storageArea;
    @JsonProperty("pull_notes") private String pullNotes;
    @JsonProperty("status_message") private String statusMessage;
    @JsonProperty("in_progress_reservation_count") private Integer inProgressReservationCount;
    @JsonProperty("quantity_available_in_storage") private Long quantityAvailableInStorage;
    @JsonProperty("status_message_expires") private String statusMessageExpires;
    @JsonProperty("projected_future_balance") private Long projectedFutureBalance;
    @JsonProperty("cost") private AmountOnlyCost cost;
    @JsonProperty("current_storage_footprint") private BigDecimal currentStorageFootprint;
    @JsonProperty("dimensions_length") private BigDecimal dimensionsLength;
    @JsonProperty("projected_future_footprint") private BigDecimal projectedFutureFootprint;
    @JsonProperty("dimensions_width") private BigDecimal dimensionsWidth;
    @JsonProperty("dimensions_unit") private String dimensionsUnit;
    @JsonProperty("dimensions_height") private BigDecimal dimensionsHeight;
    @JsonProperty("volume_unit") private String volumeUnit;
    @JsonProperty("dimensions_notes") private String dimensionsNotes;
    @JsonProperty("has_complete_dimensions") private Boolean hasCompleteDimensions;
    @JsonProperty("dimensions_packaged_length") private BigDecimal dimensionsPackagedLength;
    @JsonProperty("dimensions_packaged_width") private BigDecimal dimensionsPackagedWidth;
    @JsonProperty("dimensions_packaged_height") private BigDecimal dimensionsPackagedHeight;
    @JsonProperty("dimensions_packaged_notes") private String dimensionsPackagedNotes;
    @JsonProperty("weight") private BigDecimal weight;
    @JsonProperty("weight_notes") private String weightNotes;
    @JsonProperty("weight_packaged") private BigDecimal weightPackaged;
    @JsonProperty("weight_packaged_notes") private String weightPackagedNotes;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
    @JsonProperty("asset_created_timestamp") private String assetCreatedTimestamp;
    @JsonProperty("weight_unit") private String weightUnit;
    @JsonProperty("tags") private List<String> tags;
    @JsonProperty("optional_accessories") private List<AssetAccessory> optionalAccessories;
    @JsonProperty("custom_fields") private List<AssetCustomField> customFields;
    @JsonProperty("images") private List<AssetImageMetadata> images;
    @JsonProperty("reservations") private List<AssetReservation> reservations;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getWorkspaceId() { return workspaceId; }

    public Long getId() { return id; }

    public Integer getAssetReservationPolicyId() { return assetReservationPolicyId; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getInternalIdentifier() { return internalIdentifier; }

    public Integer getAssetTypeId() { return assetTypeId; }

    /** Can be null. */
    public String getMakeOrModel() { return makeOrModel; }

    public Integer getAssetStatusId() { return assetStatusId; }

    /** Can be null. */
    public String getAssetStatus() { return assetStatus; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public Long getDefaultStorageLocationId() { return defaultStorageLocationId; }

    /** Can be null. */
    public String getCurrentStatus() { return currentStatus; }

    /** Can be null. */
    public String getStorageLocationName() { return storageLocationName; }

    /** Can be null. */
    public String getReturnsToStorage() { return returnsToStorage; }

    /** Can be null. */
    public String getStorageLocationAddressDisplayName() { return storageLocationAddressDisplayName; }

    /** Can be null. */
    public String getStorageArea() { return storageArea; }

    /** Can be null. */
    public String getPullNotes() { return pullNotes; }

    /** Can be null. */
    public String getStatusMessage() { return statusMessage; }

    public Integer getInProgressReservationCount() { return inProgressReservationCount; }

    public Long getQuantityAvailableInStorage() { return quantityAvailableInStorage; }

    /** Can be null. */
    public String getStatusMessageExpires() { return statusMessageExpires; }

    public Long getProjectedFutureBalance() { return projectedFutureBalance; }

    /** Can be null. */
    public AmountOnlyCost getCost() { return cost; }

    public BigDecimal getCurrentStorageFootprint() { return currentStorageFootprint; }

    /** Can be null. */
    public BigDecimal getDimensionsLength() { return dimensionsLength; }

    public BigDecimal getProjectedFutureFootprint() { return projectedFutureFootprint; }

    /** Can be null. */
    public BigDecimal getDimensionsWidth() { return dimensionsWidth; }

    /** Can be null. */
    public String getDimensionsUnit() { return dimensionsUnit; }

    /** Can be null. */
    public BigDecimal getDimensionsHeight() { return dimensionsHeight; }

    /** Can be null. */
    public String getVolumeUnit() { return volumeUnit; }

    /** Can be null. */
    public String getDimensionsNotes() { return dimensionsNotes; }

    public Boolean getHasCompleteDimensions() { return hasCompleteDimensions; }

    /** Can be null. */
    public BigDecimal getDimensionsPackagedLength() { return dimensionsPackagedLength; }

    /** Can be null. */
    public BigDecimal getDimensionsPackagedWidth() { return dimensionsPackagedWidth; }

    /** Can be null. */
    public BigDecimal getDimensionsPackagedHeight() { return dimensionsPackagedHeight; }

    /** Can be null. */
    public String getDimensionsPackagedNotes() { return dimensionsPackagedNotes; }

    /** Can be null. */
    public BigDecimal getWeight() { return weight; }

    /** Can be null. */
    public String getWeightNotes() { return weightNotes; }

    /** Can be null. */
    public BigDecimal getWeightPackaged() { return weightPackaged; }

    /** Can be null. */
    public String getWeightPackagedNotes() { return weightPackagedNotes; }

    /** Can be null. */
    public String getIntegrationMetadataField1() { return integrationMetadataField1; }

    /** Can be null. */
    public String getIntegrationMetadataField2() { return integrationMetadataField2; }

    /** Can be null. */
    public String getIntegrationMetadataField3() { return integrationMetadataField3; }

    /** Can be null. */
    public String getIntegrationMetadataField4() { return integrationMetadataField4; }

    /** Can be null. */
    public String getIntegrationMetadataField5() { return integrationMetadataField5; }

    public String getAssetCreatedTimestamp() { return assetCreatedTimestamp; }

    /** Can be null. */
    public String getWeightUnit() { return weightUnit; }

    /** Can be null. */
    public List<String> getTags() { return tags; }

    /** Can be null. */
    public List<AssetAccessory> getOptionalAccessories() { return optionalAccessories; }

    /** Can be null. */
    public List<AssetCustomField> getCustomFields() { return customFields; }

    /** Can be null. */
    public List<AssetImageMetadata> getImages() { return images; }

    /** Can be null. */
    public List<AssetReservation> getReservations() { return reservations; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
