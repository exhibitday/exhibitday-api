// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** AssetReservationDetails record. */
public final class AssetReservationDetails {
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("asset_name") private String assetName;
    @JsonProperty("is_asset_owned_by_this_workspace") private Boolean isAssetOwnedByThisWorkspace;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("reservation_date") private String reservationDate;
    @JsonProperty("return_date") private String returnDate;
    @JsonProperty("storage_location_id") private Long storageLocationId;
    @JsonProperty("storage_location_name") private String storageLocationName;
    @JsonProperty("quantity") private Long quantity;
    @JsonProperty("quantity_adjustment") private Integer quantityAdjustment;
    @JsonProperty("is_quantity_editable") private Boolean isQuantityEditable;
    @JsonProperty("notes") private String notes;
    @JsonProperty("shipping_logistics_id") private Integer shippingLogisticsId;
    @JsonProperty("is_flagged") private Boolean isFlagged;
    @JsonProperty("is_starred") private Boolean isStarred;
    @JsonProperty("is_checked") private Boolean isChecked;
    @JsonProperty("asset_reservation_created_timestamp") private String assetReservationCreatedTimestamp;
    @JsonProperty("optional_accessories") private List<AssetReservationAccessory> optionalAccessories;
    @JsonProperty("logistical_records") private List<AssetReservationLogisticalRecord> logisticalRecords;
    @JsonProperty("attachments") private List<AssetReservationAttachment> attachments;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Integer getAssetTypeId() { return assetTypeId; }

    public Long getAssetId() { return assetId; }

    /** Can be null. */
    public String getAssetName() { return assetName; }

    public Boolean getIsAssetOwnedByThisWorkspace() { return isAssetOwnedByThisWorkspace; }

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
    public String getStorageLocationName() { return storageLocationName; }

    public Long getQuantity() { return quantity; }

    /** Can be null. */
    public Integer getQuantityAdjustment() { return quantityAdjustment; }

    public Boolean getIsQuantityEditable() { return isQuantityEditable; }

    /** Can be null. */
    public String getNotes() { return notes; }

    public Integer getShippingLogisticsId() { return shippingLogisticsId; }

    public Boolean getIsFlagged() { return isFlagged; }

    public Boolean getIsStarred() { return isStarred; }

    public Boolean getIsChecked() { return isChecked; }

    public String getAssetReservationCreatedTimestamp() { return assetReservationCreatedTimestamp; }

    /** Can be null. */
    public List<AssetReservationAccessory> getOptionalAccessories() { return optionalAccessories; }

    /** Can be null. */
    public List<AssetReservationLogisticalRecord> getLogisticalRecords() { return logisticalRecords; }

    /** Can be null. */
    public List<AssetReservationAttachment> getAttachments() { return attachments; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
