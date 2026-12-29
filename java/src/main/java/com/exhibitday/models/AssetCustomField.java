// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetCustomField record. */
public final class AssetCustomField {
    @JsonProperty("id") private Long id;
    @JsonProperty("field_type_id") private Integer fieldTypeId;
    @JsonProperty("name") private String name;
    @JsonProperty("is_multi_line") private Boolean isMultiLine;
    @JsonProperty("value") private String value;
    @JsonProperty("value_state") private String valueState;
    @JsonProperty("file") private AssetFileMetadata file;
    @JsonProperty("date_time") private AssetCustomDateTime dateTime;
    @JsonProperty("url") private AssetCustomUrl url;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getFieldTypeId() { return fieldTypeId; }

    /** Can be null. */
    public String getName() { return name; }

    public Boolean getIsMultiLine() { return isMultiLine; }

    /** Can be null. */
    public String getValue() { return value; }

    /** Can be null. */
    public String getValueState() { return valueState; }

    /** Can be null. */
    public AssetFileMetadata getFile() { return file; }

    /** Can be null. */
    public AssetCustomDateTime getDateTime() { return dateTime; }

    /** Can be null. */
    public AssetCustomUrl getUrl() { return url; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
