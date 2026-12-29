// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** CustomEventFieldReference record. */
public final class CustomEventFieldReference {
    @JsonProperty("label") private String label;
    @JsonProperty("value") private String value;
    @JsonProperty("notes") private String notes;
    @JsonProperty("field_name") private String fieldName;
    @JsonProperty("field_type") private String fieldType;
    @JsonProperty("field_event_tab") private String fieldEventTab;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getLabel() { return label; }

    /** Can be null. */
    public String getValue() { return value; }

    /** Can be null. */
    public String getNotes() { return notes; }

    /** Can be null. */
    public String getFieldName() { return fieldName; }

    /** Can be null. */
    public String getFieldType() { return fieldType; }

    /** Can be null. */
    public String getFieldEventTab() { return fieldEventTab; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
