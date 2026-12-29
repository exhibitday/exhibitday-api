// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetReservation record. */
public final class AssetReservation {
    @JsonProperty("id") private Long id;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("reservation_date") private String reservationDate;
    @JsonProperty("return_date") private String returnDate;
    @JsonProperty("storage_location_id") private Long storageLocationId;
    @JsonProperty("quantity_adjustment") private Integer quantityAdjustment;
    @JsonProperty("notes") private String notes;
    @JsonProperty("shipping_logistics_id") private Integer shippingLogisticsId;
    @JsonProperty("quantity") private Long quantity;
    @JsonProperty("is_flagged") private Boolean isFlagged;
    @JsonProperty("is_starred") private Boolean isStarred;
    @JsonProperty("is_checked") private Boolean isChecked;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getAssetTypeId() { return assetTypeId; }

    public Long getAssetId() { return assetId; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public String getReservationDate() { return reservationDate; }

    /** Can be null. */
    public String getReturnDate() { return returnDate; }

    /** Can be null. */
    public Long getStorageLocationId() { return storageLocationId; }

    /** Can be null. */
    public Integer getQuantityAdjustment() { return quantityAdjustment; }

    /** Can be null. */
    public String getNotes() { return notes; }

    public Integer getShippingLogisticsId() { return shippingLogisticsId; }

    public Long getQuantity() { return quantity; }

    public Boolean getIsFlagged() { return isFlagged; }

    public Boolean getIsStarred() { return isStarred; }

    public Boolean getIsChecked() { return isChecked; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
