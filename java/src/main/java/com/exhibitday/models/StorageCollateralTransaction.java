// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** StorageCollateralTransaction record. */
public final class StorageCollateralTransaction {
    @JsonProperty("id") private Long id;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("asset_name") private String assetName;
    @JsonProperty("asset_status_id") private Integer assetStatusId;
    @JsonProperty("storage_location_id") private Long storageLocationId;
    @JsonProperty("storage_location_name") private String storageLocationName;
    @JsonProperty("effective_date") private String effectiveDate;
    @JsonProperty("return_date") private String returnDate;
    @JsonProperty("quantity_adjustment") private Integer quantityAdjustment;
    @JsonProperty("quantity") private Long quantity;
    @JsonProperty("is_quantity_editable") private Boolean isQuantityEditable;
    @JsonProperty("inventory_balance_on_date") private Long inventoryBalanceOnDate;
    @JsonProperty("is_event_reservation") private Boolean isEventReservation;
    @JsonProperty("reservation_id") private Long reservationId;
    @JsonProperty("inventory_adjustment_id") private Long inventoryAdjustmentId;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("notes") private String notes;
    @JsonProperty("shipping_logistics_id") private Integer shippingLogisticsId;
    @JsonProperty("is_flagged") private Boolean isFlagged;
    @JsonProperty("is_starred") private Boolean isStarred;
    @JsonProperty("is_checked") private Boolean isChecked;
    @JsonProperty("collateral_transaction_created_timestamp") private String collateralTransactionCreatedTimestamp;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getAssetId() { return assetId; }

    /** Can be null. */
    public String getAssetName() { return assetName; }

    public Integer getAssetStatusId() { return assetStatusId; }

    public Long getStorageLocationId() { return storageLocationId; }

    /** Can be null. */
    public String getStorageLocationName() { return storageLocationName; }

    /** Can be null. */
    public String getEffectiveDate() { return effectiveDate; }

    /** Can be null. */
    public String getReturnDate() { return returnDate; }

    public Integer getQuantityAdjustment() { return quantityAdjustment; }

    public Long getQuantity() { return quantity; }

    public Boolean getIsQuantityEditable() { return isQuantityEditable; }

    public Long getInventoryBalanceOnDate() { return inventoryBalanceOnDate; }

    public Boolean getIsEventReservation() { return isEventReservation; }

    /** Can be null. */
    public Long getReservationId() { return reservationId; }

    /** Can be null. */
    public Long getInventoryAdjustmentId() { return inventoryAdjustmentId; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public String getNotes() { return notes; }

    public Integer getShippingLogisticsId() { return shippingLogisticsId; }

    public Boolean getIsFlagged() { return isFlagged; }

    public Boolean getIsStarred() { return isStarred; }

    public Boolean getIsChecked() { return isChecked; }

    public String getCollateralTransactionCreatedTimestamp() { return collateralTransactionCreatedTimestamp; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
