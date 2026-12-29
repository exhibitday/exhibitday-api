// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** EventCollectionAttachment record. */
public final class EventCollectionAttachment {
    @JsonProperty("id") private Long id;
    @JsonProperty("filename") private String filename;
    @JsonProperty("description") private String description;
    @JsonProperty("is_invoice") private Boolean isInvoice;
    @JsonProperty("attachment_created_timestamp") private String attachmentCreatedTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public String getFilename() { return filename; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Boolean getIsInvoice() { return isInvoice; }

    public String getAttachmentCreatedTimestamp() { return attachmentCreatedTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
