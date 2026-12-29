// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookNetworkingFields record. */
public final class PlaybookNetworkingFields {
    @JsonProperty("host_or_sponsor") private String hostOrSponsor;
    @JsonProperty("preparation_requirements") private String preparationRequirements;
    @JsonProperty("rsvp_status_id") private Long rsvpStatusId;
    @JsonProperty("access_level_id") private Long accessLevelId;
    @JsonProperty("attendance_priority_id") private Long attendancePriorityId;
    @JsonProperty("internal_objective") private String internalObjective;
    @JsonProperty("invited_audience") private String invitedAudience;
    @JsonProperty("dress_code_id") private Long dressCodeId;
    @JsonProperty("confirmation_number") private String confirmationNumber;
    @JsonProperty("guest_allowance") private String guestAllowance;
    @JsonProperty("meeting_point") private String meetingPoint;
    @JsonProperty("rsvp_registration_url") private String rsvpRegistrationUrl;
    @JsonProperty("expected_attendance") private String expectedAttendance;
    @JsonProperty("team_meet_up_time") private String teamMeetUpTime;
    @JsonProperty("admission_registration_required") private Boolean admissionRegistrationRequired;
    @JsonProperty("admission_ticket_required") private Boolean admissionTicketRequired;
    @JsonProperty("admission_invitation_required") private Boolean admissionInvitationRequired;
    @JsonProperty("admission_credential_required") private Boolean admissionCredentialRequired;
    @JsonProperty("rsvp_registration_deadline") private String rsvpRegistrationDeadline;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getHostOrSponsor() { return hostOrSponsor; }

    /** Can be null. */
    public String getPreparationRequirements() { return preparationRequirements; }

    /** Can be null. */
    public Long getRsvpStatusId() { return rsvpStatusId; }

    /** Can be null. */
    public Long getAccessLevelId() { return accessLevelId; }

    /** Can be null. */
    public Long getAttendancePriorityId() { return attendancePriorityId; }

    /** Can be null. */
    public String getInternalObjective() { return internalObjective; }

    /** Can be null. */
    public String getInvitedAudience() { return invitedAudience; }

    /** Can be null. */
    public Long getDressCodeId() { return dressCodeId; }

    /** Can be null. */
    public String getConfirmationNumber() { return confirmationNumber; }

    /** Can be null. */
    public String getGuestAllowance() { return guestAllowance; }

    /** Can be null. */
    public String getMeetingPoint() { return meetingPoint; }

    /** Can be null. */
    public String getRsvpRegistrationUrl() { return rsvpRegistrationUrl; }

    /** Can be null. */
    public String getExpectedAttendance() { return expectedAttendance; }

    /** Can be null. */
    public String getTeamMeetUpTime() { return teamMeetUpTime; }

    /** Can be null. */
    public Boolean getAdmissionRegistrationRequired() { return admissionRegistrationRequired; }

    /** Can be null. */
    public Boolean getAdmissionTicketRequired() { return admissionTicketRequired; }

    /** Can be null. */
    public Boolean getAdmissionInvitationRequired() { return admissionInvitationRequired; }

    /** Can be null. */
    public Boolean getAdmissionCredentialRequired() { return admissionCredentialRequired; }

    /** Can be null. */
    public String getRsvpRegistrationDeadline() { return rsvpRegistrationDeadline; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
