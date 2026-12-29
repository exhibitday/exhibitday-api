// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetImageMetadata record. */
public final class AssetImageMetadata {
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("image_filename") private String imageFilename;
    @JsonProperty("image_last_update_timestamp") private String imageLastUpdateTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getDisplayRank() { return displayRank; }

    /** Can be null. */
    public String getImageFilename() { return imageFilename; }

    public String getImageLastUpdateTimestamp() { return imageLastUpdateTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
