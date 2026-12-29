// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookMeetingFields record. */
public final class PlaybookMeetingFields {
    @JsonProperty("meeting_format_id") private Long meetingFormatId;
    @JsonProperty("organization") private String organization;
    @JsonProperty("virtual_meeting_url") private String virtualMeetingUrl;
    @JsonProperty("purpose") private String purpose;
    @JsonProperty("agenda") private String agenda;
    @JsonProperty("preparation_requirements") private String preparationRequirements;
    @JsonProperty("desired_outcome") private String desiredOutcome;
    @JsonProperty("actual_outcome") private String actualOutcome;
    @JsonProperty("next_steps") private String nextSteps;
    @JsonProperty("follow_up_date") private String followUpDate;
    @JsonProperty("external_attendees") private String externalAttendees;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getMeetingFormatId() { return meetingFormatId; }

    /** Can be null. */
    public String getOrganization() { return organization; }

    /** Can be null. */
    public String getVirtualMeetingUrl() { return virtualMeetingUrl; }

    /** Can be null. */
    public String getPurpose() { return purpose; }

    /** Can be null. */
    public String getAgenda() { return agenda; }

    /** Can be null. */
    public String getPreparationRequirements() { return preparationRequirements; }

    /** Can be null. */
    public String getDesiredOutcome() { return desiredOutcome; }

    /** Can be null. */
    public String getActualOutcome() { return actualOutcome; }

    /** Can be null. */
    public String getNextSteps() { return nextSteps; }

    /** Can be null. */
    public String getFollowUpDate() { return followUpDate; }

    /** Can be null. */
    public String getExternalAttendees() { return externalAttendees; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
