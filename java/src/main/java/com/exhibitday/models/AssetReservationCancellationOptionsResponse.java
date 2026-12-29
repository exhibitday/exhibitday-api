// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** AssetReservationCancellationOptionsResponse record. */
public final class AssetReservationCancellationOptionsResponse {
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("reservation_id") private Long reservationId;
    @JsonProperty("is_event_reservation") private Boolean isEventReservation;
    @JsonProperty("can_cancel") private Boolean canCancel;
    @JsonProperty("can_choose_inventory_outcome") private Boolean canChooseInventoryOutcome;
    @JsonProperty("is_recorded_history") private Boolean isRecordedHistory;
    @JsonProperty("suggested_inventory_outcome") private String suggestedInventoryOutcome;
    @JsonProperty("has_suggested_outcome") private Boolean hasSuggestedOutcome;
    @JsonProperty("requires_explicit_inventory_outcome") private Boolean requiresExplicitInventoryOutcome;
    @JsonProperty("unavailable_message") private String unavailableMessage;
    @JsonProperty("inventory_outcomes") private List<AssetReservationCancellationOutcome> inventoryOutcomes;
    @JsonProperty("can_record_return") private Boolean canRecordReturn;
    @JsonProperty("suggested_return_quantity") private Long suggestedReturnQuantity;
    @JsonProperty("suggested_return_date") private String suggestedReturnDate;
    @JsonProperty("suggested_receiving_storage_location_id") private Long suggestedReceivingStorageLocationId;
    @JsonProperty("receiving_storage_locations") private List<AssetReservationCancellationReceivingLocation> receivingStorageLocations;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getAssetTypeId() { return assetTypeId; }

    public Long getAssetId() { return assetId; }

    public Long getReservationId() { return reservationId; }

    public Boolean getIsEventReservation() { return isEventReservation; }

    public Boolean getCanCancel() { return canCancel; }

    public Boolean getCanChooseInventoryOutcome() { return canChooseInventoryOutcome; }

    public Boolean getIsRecordedHistory() { return isRecordedHistory; }

    /** Can be null. */
    public String getSuggestedInventoryOutcome() { return suggestedInventoryOutcome; }

    public Boolean getHasSuggestedOutcome() { return hasSuggestedOutcome; }

    public Boolean getRequiresExplicitInventoryOutcome() { return requiresExplicitInventoryOutcome; }

    /** Can be null. */
    public String getUnavailableMessage() { return unavailableMessage; }

    /** Can be null. */
    public List<AssetReservationCancellationOutcome> getInventoryOutcomes() { return inventoryOutcomes; }

    public Boolean getCanRecordReturn() { return canRecordReturn; }

    /** Can be null. */
    public Long getSuggestedReturnQuantity() { return suggestedReturnQuantity; }

    /** Can be null. */
    public String getSuggestedReturnDate() { return suggestedReturnDate; }

    /** Can be null. */
    public Long getSuggestedReceivingStorageLocationId() { return suggestedReceivingStorageLocationId; }

    /** Can be null. */
    public List<AssetReservationCancellationReceivingLocation> getReceivingStorageLocations() { return receivingStorageLocations; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
