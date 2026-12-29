// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's audio video details. */
public final class EventsBoothServicesAudioVideoInput extends RequestValues {
    /** Equipment / Services Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput equipmentServicesRequired(String value) { put("equipment_services_required", value); return this; }

    /** Display / Screen Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput displayScreenRequirements(String value) { put("display_screen_requirements", value); return this; }

    /** Audio / Microphone Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput audioMicrophoneRequirements(String value) { put("audio_microphone_requirements", value); return this; }

    /** Playback / Input Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput playbackSourceRequirements(String value) { put("playback_source_requirements", value); return this; }

    /** Mounting / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput mountingPlacementRequirements(String value) { put("mounting_placement_requirements", value); return this; }

    /** Power / Network Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput powerConnectivityRequirements(String value) { put("power_connectivity_requirements", value); return this; }

    /** Installation / Testing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 2. */
    public EventsBoothServicesAudioVideoInput setupTestingRequirements(String value) { put("setup_testing_requirements", value); return this; }
}
