// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceSignageFields record. */
public final class BoothServiceSignageFields {
    @JsonProperty("sign_graphic_type") private String signGraphicType;
    @JsonProperty("quantity") private String quantity;
    @JsonProperty("dimensions") private String dimensions;
    @JsonProperty("material_finish") private String materialFinish;
    @JsonProperty("placement_location") private String placementLocation;
    @JsonProperty("mounting_installation_requirements") private String mountingInstallationRequirements;
    @JsonProperty("artwork_specifications") private String artworkSpecifications;
    @JsonProperty("artwork_due_date") private String artworkDueDate;
    @JsonProperty("artwork_status_id") private Long artworkStatusId;
    @JsonProperty("delivery_installation_due_date") private String deliveryInstallationDueDate;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getSignGraphicType() { return signGraphicType; }

    /** Can be null. */
    public String getQuantity() { return quantity; }

    /** Can be null. */
    public String getDimensions() { return dimensions; }

    /** Can be null. */
    public String getMaterialFinish() { return materialFinish; }

    /** Can be null. */
    public String getPlacementLocation() { return placementLocation; }

    /** Can be null. */
    public String getMountingInstallationRequirements() { return mountingInstallationRequirements; }

    /** Can be null. */
    public String getArtworkSpecifications() { return artworkSpecifications; }

    /** Can be null. */
    public String getArtworkDueDate() { return artworkDueDate; }

    /** Can be null. */
    public Long getArtworkStatusId() { return artworkStatusId; }

    /** Can be null. */
    public String getDeliveryInstallationDueDate() { return deliveryInstallationDueDate; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
