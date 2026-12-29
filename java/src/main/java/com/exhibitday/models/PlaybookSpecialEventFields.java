// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookSpecialEventFields record. */
public final class PlaybookSpecialEventFields {
    @JsonProperty("required_headcount") private String requiredHeadcount;
    @JsonProperty("staffing_status_id") private Long staffingStatusId;
    @JsonProperty("participant_registration_status_id") private Long participantRegistrationStatusId;
    @JsonProperty("participant_waiver_status_id") private Long participantWaiverStatusId;
    @JsonProperty("organizer") private String organizer;
    @JsonProperty("ticket_confirmation_number") private String ticketConfirmationNumber;
    @JsonProperty("participation_instructions") private String participationInstructions;
    @JsonProperty("attire_requirements") private String attireRequirements;
    @JsonProperty("capacity_group_size") private String capacityGroupSize;
    @JsonProperty("waiver_required") private Boolean waiverRequired;
    @JsonProperty("waiver_status_id") private Long waiverStatusId;
    @JsonProperty("eligibility_restrictions") private String eligibilityRestrictions;
    @JsonProperty("weather_dependent") private Boolean weatherDependent;
    @JsonProperty("contingency_plan") private String contingencyPlan;
    @JsonProperty("safety_instructions") private String safetyInstructions;
    @JsonProperty("emergency_contact_name") private String emergencyContactName;
    @JsonProperty("emergency_contact_phone") private String emergencyContactPhone;
    @JsonProperty("on_site_contact_name") private String onSiteContactName;
    @JsonProperty("on_site_contact_phone") private String onSiteContactPhone;
    @JsonProperty("on_site_contact_email") private String onSiteContactEmail;
    @JsonProperty("report_checkin_time") private String reportCheckinTime;
    @JsonProperty("meeting_checkin_point") private String meetingCheckinPoint;
    @JsonProperty("participants_guests") private String participantsGuests;
    @JsonProperty("admission_registration_required") private Boolean admissionRegistrationRequired;
    @JsonProperty("admission_ticket_required") private Boolean admissionTicketRequired;
    @JsonProperty("admission_invitation_required") private Boolean admissionInvitationRequired;
    @JsonProperty("admission_credential_required") private Boolean admissionCredentialRequired;
    @JsonProperty("registration_status_id") private Long registrationStatusId;
    @JsonProperty("registration_deadline") private String registrationDeadline;
    @JsonProperty("registration_url") private String registrationUrl;
    @JsonProperty("waiver_deadline") private String waiverDeadline;
    @JsonProperty("preparation_requirements") private String preparationRequirements;
    @JsonProperty("floor_walk_exhibitors_areas") private String floorWalkExhibitorsAreas;
    @JsonProperty("floor_walk_visit_focus") private String floorWalkVisitFocus;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getRequiredHeadcount() { return requiredHeadcount; }

    /** Can be null. */
    public Long getStaffingStatusId() { return staffingStatusId; }

    /** Can be null. */
    public Long getParticipantRegistrationStatusId() { return participantRegistrationStatusId; }

    /** Can be null. */
    public Long getParticipantWaiverStatusId() { return participantWaiverStatusId; }

    /** Can be null. */
    public String getOrganizer() { return organizer; }

    /** Can be null. */
    public String getTicketConfirmationNumber() { return ticketConfirmationNumber; }

    /** Can be null. */
    public String getParticipationInstructions() { return participationInstructions; }

    /** Can be null. */
    public String getAttireRequirements() { return attireRequirements; }

    /** Can be null. */
    public String getCapacityGroupSize() { return capacityGroupSize; }

    /** Can be null. */
    public Boolean getWaiverRequired() { return waiverRequired; }

    /** Can be null. */
    public Long getWaiverStatusId() { return waiverStatusId; }

    /** Can be null. */
    public String getEligibilityRestrictions() { return eligibilityRestrictions; }

    /** Can be null. */
    public Boolean getWeatherDependent() { return weatherDependent; }

    /** Can be null. */
    public String getContingencyPlan() { return contingencyPlan; }

    /** Can be null. */
    public String getSafetyInstructions() { return safetyInstructions; }

    /** Can be null. */
    public String getEmergencyContactName() { return emergencyContactName; }

    /** Can be null. */
    public String getEmergencyContactPhone() { return emergencyContactPhone; }

    /** Can be null. */
    public String getOnSiteContactName() { return onSiteContactName; }

    /** Can be null. */
    public String getOnSiteContactPhone() { return onSiteContactPhone; }

    /** Can be null. */
    public String getOnSiteContactEmail() { return onSiteContactEmail; }

    /** Can be null. */
    public String getReportCheckinTime() { return reportCheckinTime; }

    /** Can be null. */
    public String getMeetingCheckinPoint() { return meetingCheckinPoint; }

    /** Can be null. */
    public String getParticipantsGuests() { return participantsGuests; }

    /** Can be null. */
    public Boolean getAdmissionRegistrationRequired() { return admissionRegistrationRequired; }

    /** Can be null. */
    public Boolean getAdmissionTicketRequired() { return admissionTicketRequired; }

    /** Can be null. */
    public Boolean getAdmissionInvitationRequired() { return admissionInvitationRequired; }

    /** Can be null. */
    public Boolean getAdmissionCredentialRequired() { return admissionCredentialRequired; }

    /** Can be null. */
    public Long getRegistrationStatusId() { return registrationStatusId; }

    /** Can be null. */
    public String getRegistrationDeadline() { return registrationDeadline; }

    /** Can be null. */
    public String getRegistrationUrl() { return registrationUrl; }

    /** Can be null. */
    public String getWaiverDeadline() { return waiverDeadline; }

    /** Can be null. */
    public String getPreparationRequirements() { return preparationRequirements; }

    /** Can be null. */
    public String getFloorWalkExhibitorsAreas() { return floorWalkExhibitorsAreas; }

    /** Can be null. */
    public String getFloorWalkVisitFocus() { return floorWalkVisitFocus; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
