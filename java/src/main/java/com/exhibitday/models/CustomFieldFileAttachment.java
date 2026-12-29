// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** CustomFieldFileAttachment record. */
public final class CustomFieldFileAttachment {
    @JsonProperty("field_name") private String fieldName;
    @JsonProperty("field_label") private String fieldLabel;
    @JsonProperty("is_hidden") private Boolean isHidden;
    @JsonProperty("file_attachment") private ScopedAttachment fileAttachment;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getFieldName() { return fieldName; }

    /** Can be null. */
    public String getFieldLabel() { return fieldLabel; }

    public Boolean getIsHidden() { return isHidden; }

    /** Can be null. */
    public ScopedAttachment getFileAttachment() { return fileAttachment; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
