// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** AssetImageGalleryWithRecordRevision record. */
public final class AssetImageGalleryWithRecordRevision {
    @JsonProperty("record_revision") private String recordRevision;
    @JsonProperty("images") private List<AssetImageInfo> images;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Can be null. */
    public List<AssetImageInfo> getImages() { return images; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
