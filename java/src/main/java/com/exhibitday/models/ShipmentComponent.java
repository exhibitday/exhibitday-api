// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** ShipmentComponent record. */
public final class ShipmentComponent {
    @JsonProperty("id") private Long id;
    @JsonProperty("component_type_id") private Integer componentTypeId;
    @JsonProperty("component_type") private String componentType;
    @JsonProperty("description") private String description;
    @JsonProperty("tracking_number") private String trackingNumber;
    @JsonProperty("dimensions_length") private BigDecimal dimensionsLength;
    @JsonProperty("dimensions_width") private BigDecimal dimensionsWidth;
    @JsonProperty("dimensions_height") private BigDecimal dimensionsHeight;
    @JsonProperty("weight") private BigDecimal weight;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public Integer getComponentTypeId() { return componentTypeId; }

    /** Can be null. */
    public String getComponentType() { return componentType; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public String getTrackingNumber() { return trackingNumber; }

    /** Can be null. */
    public BigDecimal getDimensionsLength() { return dimensionsLength; }

    /** Can be null. */
    public BigDecimal getDimensionsWidth() { return dimensionsWidth; }

    /** Can be null. */
    public BigDecimal getDimensionsHeight() { return dimensionsHeight; }

    /** Can be null. */
    public BigDecimal getWeight() { return weight; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
