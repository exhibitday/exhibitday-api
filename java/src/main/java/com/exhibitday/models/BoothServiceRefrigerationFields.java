// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceRefrigerationFields record. */
public final class BoothServiceRefrigerationFields {
    @JsonProperty("equipment_items_required") private String equipmentItemsRequired;
    @JsonProperty("capacity_dimension_requirements") private String capacityDimensionRequirements;
    @JsonProperty("temperature_requirements") private String temperatureRequirements;
    @JsonProperty("power_requirements") private String powerRequirements;
    @JsonProperty("water_drain_requirements") private String waterDrainRequirements;
    @JsonProperty("placement_installation_requirements") private String placementInstallationRequirements;
    @JsonProperty("delivery_pickup_requirements") private String deliveryPickupRequirements;
    @JsonProperty("return_cleaning_requirements") private String returnCleaningRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getEquipmentItemsRequired() { return equipmentItemsRequired; }

    /** Can be null. */
    public String getCapacityDimensionRequirements() { return capacityDimensionRequirements; }

    /** Can be null. */
    public String getTemperatureRequirements() { return temperatureRequirements; }

    /** Can be null. */
    public String getPowerRequirements() { return powerRequirements; }

    /** Can be null. */
    public String getWaterDrainRequirements() { return waterDrainRequirements; }

    /** Can be null. */
    public String getPlacementInstallationRequirements() { return placementInstallationRequirements; }

    /** Can be null. */
    public String getDeliveryPickupRequirements() { return deliveryPickupRequirements; }

    /** Can be null. */
    public String getReturnCleaningRequirements() { return returnCleaningRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
