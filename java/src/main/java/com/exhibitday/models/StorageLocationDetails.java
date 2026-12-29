// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** StorageLocationDetails record. */
public final class StorageLocationDetails {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("id") private Long id;
    @JsonProperty("name") private String name;
    @JsonProperty("address") private String address;
    @JsonProperty("address_display_name") private String addressDisplayName;
    @JsonProperty("point_of_contact_name") private String pointOfContactName;
    @JsonProperty("point_of_contact_phone") private String pointOfContactPhone;
    @JsonProperty("point_of_contact_email") private String pointOfContactEmail;
    @JsonProperty("storage_location_created_timestamp") private String storageLocationCreatedTimestamp;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Long getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getAddress() { return address; }

    /** Can be null. */
    public String getAddressDisplayName() { return addressDisplayName; }

    /** Can be null. */
    public String getPointOfContactName() { return pointOfContactName; }

    /** Can be null. */
    public String getPointOfContactPhone() { return pointOfContactPhone; }

    /** Can be null. */
    public String getPointOfContactEmail() { return pointOfContactEmail; }

    public String getStorageLocationCreatedTimestamp() { return storageLocationCreatedTimestamp; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
