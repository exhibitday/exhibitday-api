// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceMeetingSpaceFields record. */
public final class BoothServiceMeetingSpaceFields {
    @JsonProperty("room_space_name") private String roomSpaceName;
    @JsonProperty("capacity") private String capacity;
    @JsonProperty("room_setup_seating_arrangement") private String roomSetupSeatingArrangement;
    @JsonProperty("access_credential_requirements") private String accessCredentialRequirements;
    @JsonProperty("signage_requirements") private String signageRequirements;
    @JsonProperty("other_space_requirements") private String otherSpaceRequirements;
    @JsonProperty("room_space_location") private String roomSpaceLocation;
    @JsonProperty("av_included") private Boolean avIncluded;
    @JsonProperty("internet_included") private Boolean internetIncluded;
    @JsonProperty("catering_included") private Boolean cateringIncluded;
    @JsonProperty("included_services_amenities_details") private String includedServicesAmenitiesDetails;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getRoomSpaceName() { return roomSpaceName; }

    /** Can be null. */
    public String getCapacity() { return capacity; }

    /** Can be null. */
    public String getRoomSetupSeatingArrangement() { return roomSetupSeatingArrangement; }

    /** Can be null. */
    public String getAccessCredentialRequirements() { return accessCredentialRequirements; }

    /** Can be null. */
    public String getSignageRequirements() { return signageRequirements; }

    /** Can be null. */
    public String getOtherSpaceRequirements() { return otherSpaceRequirements; }

    /** Can be null. */
    public String getRoomSpaceLocation() { return roomSpaceLocation; }

    /** Can be null. */
    public Boolean getAvIncluded() { return avIncluded; }

    /** Can be null. */
    public Boolean getInternetIncluded() { return internetIncluded; }

    /** Can be null. */
    public Boolean getCateringIncluded() { return cateringIncluded; }

    /** Can be null. */
    public String getIncludedServicesAmenitiesDetails() { return includedServicesAmenitiesDetails; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
