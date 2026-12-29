// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceFloralFields record. */
public final class BoothServiceFloralFields {
    @JsonProperty("arrangement_decor_type") private String arrangementDecorType;
    @JsonProperty("quantity") private String quantity;
    @JsonProperty("color_theme") private String colorTheme;
    @JsonProperty("placement") private String placement;
    @JsonProperty("container_planter_requirements") private String containerPlanterRequirements;
    @JsonProperty("refresh_maintenance_requirements") private String refreshMaintenanceRequirements;
    @JsonProperty("removal_pickup_requirements") private String removalPickupRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getArrangementDecorType() { return arrangementDecorType; }

    /** Can be null. */
    public String getQuantity() { return quantity; }

    /** Can be null. */
    public String getColorTheme() { return colorTheme; }

    /** Can be null. */
    public String getPlacement() { return placement; }

    /** Can be null. */
    public String getContainerPlanterRequirements() { return containerPlanterRequirements; }

    /** Can be null. */
    public String getRefreshMaintenanceRequirements() { return refreshMaintenanceRequirements; }

    /** Can be null. */
    public String getRemovalPickupRequirements() { return removalPickupRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
