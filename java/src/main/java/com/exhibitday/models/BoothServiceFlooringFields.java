// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceFlooringFields record. */
public final class BoothServiceFlooringFields {
    @JsonProperty("flooring_type") private String flooringType;
    @JsonProperty("color_finish") private String colorFinish;
    @JsonProperty("area_dimensions") private String areaDimensions;
    @JsonProperty("padding_required") private Boolean paddingRequired;
    @JsonProperty("edge_transition_requirements") private String edgeTransitionRequirements;
    @JsonProperty("installation_requirements") private String installationRequirements;
    @JsonProperty("removal_requirements") private String removalRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getFlooringType() { return flooringType; }

    /** Can be null. */
    public String getColorFinish() { return colorFinish; }

    /** Can be null. */
    public String getAreaDimensions() { return areaDimensions; }

    /** Can be null. */
    public Boolean getPaddingRequired() { return paddingRequired; }

    /** Can be null. */
    public String getEdgeTransitionRequirements() { return edgeTransitionRequirements; }

    /** Can be null. */
    public String getInstallationRequirements() { return installationRequirements; }

    /** Can be null. */
    public String getRemovalRequirements() { return removalRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
