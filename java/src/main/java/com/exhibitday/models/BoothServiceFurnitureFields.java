// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceFurnitureFields record. */
public final class BoothServiceFurnitureFields {
    @JsonProperty("furniture_items_required") private String furnitureItemsRequired;
    @JsonProperty("dimensions_size") private String dimensionsSize;
    @JsonProperty("color_finish") private String colorFinish;
    @JsonProperty("placement_area") private String placementArea;
    @JsonProperty("assembly_placement_requirements") private String assemblyPlacementRequirements;
    @JsonProperty("return_pickup_requirements") private String returnPickupRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getFurnitureItemsRequired() { return furnitureItemsRequired; }

    /** Can be null. */
    public String getDimensionsSize() { return dimensionsSize; }

    /** Can be null. */
    public String getColorFinish() { return colorFinish; }

    /** Can be null. */
    public String getPlacementArea() { return placementArea; }

    /** Can be null. */
    public String getAssemblyPlacementRequirements() { return assemblyPlacementRequirements; }

    /** Can be null. */
    public String getReturnPickupRequirements() { return returnPickupRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
