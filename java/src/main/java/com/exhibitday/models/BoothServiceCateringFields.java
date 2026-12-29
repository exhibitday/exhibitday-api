// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceCateringFields record. */
public final class BoothServiceCateringFields {
    @JsonProperty("service_meal_period") private String serviceMealPeriod;
    @JsonProperty("food_beverage_menu_requirements") private String foodBeverageMenuRequirements;
    @JsonProperty("expected_guest_count") private String expectedGuestCount;
    @JsonProperty("service_style") private String serviceStyle;
    @JsonProperty("dietary_allergy_requirements") private String dietaryAllergyRequirements;
    @JsonProperty("serving_supplies_requirements") private String servingSuppliesRequirements;
    @JsonProperty("equipment_requirements") private String equipmentRequirements;
    @JsonProperty("utility_requirements") private String utilityRequirements;
    @JsonProperty("service_area_placement") private String serviceAreaPlacement;
    @JsonProperty("replenishment_service_requirements") private String replenishmentServiceRequirements;
    @JsonProperty("service_staff_requirements") private String serviceStaffRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getServiceMealPeriod() { return serviceMealPeriod; }

    /** Can be null. */
    public String getFoodBeverageMenuRequirements() { return foodBeverageMenuRequirements; }

    /** Can be null. */
    public String getExpectedGuestCount() { return expectedGuestCount; }

    /** Can be null. */
    public String getServiceStyle() { return serviceStyle; }

    /** Can be null. */
    public String getDietaryAllergyRequirements() { return dietaryAllergyRequirements; }

    /** Can be null. */
    public String getServingSuppliesRequirements() { return servingSuppliesRequirements; }

    /** Can be null. */
    public String getEquipmentRequirements() { return equipmentRequirements; }

    /** Can be null. */
    public String getUtilityRequirements() { return utilityRequirements; }

    /** Can be null. */
    public String getServiceAreaPlacement() { return serviceAreaPlacement; }

    /** Can be null. */
    public String getReplenishmentServiceRequirements() { return replenishmentServiceRequirements; }

    /** Can be null. */
    public String getServiceStaffRequirements() { return serviceStaffRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
