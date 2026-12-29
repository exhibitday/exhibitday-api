// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** InventoryAdjustmentDetails record. */
public final class InventoryAdjustmentDetails {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("id") private Long id;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("asset_name") private String assetName;
    @JsonProperty("storage_location_id") private Long storageLocationId;
    @JsonProperty("storage_location_name") private String storageLocationName;
    @JsonProperty("effective_date") private String effectiveDate;
    @JsonProperty("return_date") private String returnDate;
    @JsonProperty("quantity_adjustment") private Integer quantityAdjustment;
    @JsonProperty("quantity") private Long quantity;
    @JsonProperty("is_increase") private Boolean isIncrease;
    @JsonProperty("is_quantity_editable") private Boolean isQuantityEditable;
    @JsonProperty("description") private String description;
    @JsonProperty("shipping_logistics_id") private Integer shippingLogisticsId;
    @JsonProperty("is_flagged") private Boolean isFlagged;
    @JsonProperty("is_starred") private Boolean isStarred;
    @JsonProperty("is_checked") private Boolean isChecked;
    @JsonProperty("inventory_adjustment_created_timestamp") private String inventoryAdjustmentCreatedTimestamp;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Long getId() { return id; }

    public Long getAssetId() { return assetId; }

    /** Can be null. */
    public String getAssetName() { return assetName; }

    /** Can be null. */
    public Long getStorageLocationId() { return storageLocationId; }

    /** Can be null. */
    public String getStorageLocationName() { return storageLocationName; }

    /** Can be null. */
    public String getEffectiveDate() { return effectiveDate; }

    /** Can be null. */
    public String getReturnDate() { return returnDate; }

    public Integer getQuantityAdjustment() { return quantityAdjustment; }

    public Long getQuantity() { return quantity; }

    public Boolean getIsIncrease() { return isIncrease; }

    public Boolean getIsQuantityEditable() { return isQuantityEditable; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Integer getShippingLogisticsId() { return shippingLogisticsId; }

    public Boolean getIsFlagged() { return isFlagged; }

    public Boolean getIsStarred() { return isStarred; }

    public Boolean getIsChecked() { return isChecked; }

    public String getInventoryAdjustmentCreatedTimestamp() { return inventoryAdjustmentCreatedTimestamp; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
