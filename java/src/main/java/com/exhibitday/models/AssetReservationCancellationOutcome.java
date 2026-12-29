// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetReservationCancellationOutcome record. */
public final class AssetReservationCancellationOutcome {
    @JsonProperty("value") private String value;
    @JsonProperty("label") private String label;
    @JsonProperty("effect") private String effect;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getValue() { return value; }

    /** Can be null. */
    public String getLabel() { return label; }

    /** Can be null. */
    public String getEffect() { return effect; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
