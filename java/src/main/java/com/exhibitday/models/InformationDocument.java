// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** InformationDocument record. */
public final class InformationDocument {
    @JsonProperty("field_name") private String fieldName;
    @JsonProperty("url") private String url;
    @JsonProperty("file_attachment") private ScopedAttachment fileAttachment;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getFieldName() { return fieldName; }

    /** Can be null. */
    public String getUrl() { return url; }

    /** Can be null. */
    public ScopedAttachment getFileAttachment() { return fileAttachment; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
