// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceAudioVideoFields record. */
public final class BoothServiceAudioVideoFields {
    @JsonProperty("equipment_services_required") private String equipmentServicesRequired;
    @JsonProperty("display_screen_requirements") private String displayScreenRequirements;
    @JsonProperty("audio_microphone_requirements") private String audioMicrophoneRequirements;
    @JsonProperty("playback_source_requirements") private String playbackSourceRequirements;
    @JsonProperty("mounting_placement_requirements") private String mountingPlacementRequirements;
    @JsonProperty("power_connectivity_requirements") private String powerConnectivityRequirements;
    @JsonProperty("setup_testing_requirements") private String setupTestingRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getEquipmentServicesRequired() { return equipmentServicesRequired; }

    /** Can be null. */
    public String getDisplayScreenRequirements() { return displayScreenRequirements; }

    /** Can be null. */
    public String getAudioMicrophoneRequirements() { return audioMicrophoneRequirements; }

    /** Can be null. */
    public String getPlaybackSourceRequirements() { return playbackSourceRequirements; }

    /** Can be null. */
    public String getMountingPlacementRequirements() { return mountingPlacementRequirements; }

    /** Can be null. */
    public String getPowerConnectivityRequirements() { return powerConnectivityRequirements; }

    /** Can be null. */
    public String getSetupTestingRequirements() { return setupTestingRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
