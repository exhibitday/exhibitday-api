// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesSpecialEventInput extends RequestValues {
    /** Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput requiredHeadcount(String value) { put("required_headcount", value); return this; }

    /** Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesSpecialEventInput staffingStatusId(Long value) { put("staffing_status_id", value); return this; }

    public EventsPlaybookActivitiesSpecialEventInput staffingStatusId(long value) { put("staffing_status_id", value); return this; }

    /** Participant Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesSpecialEventInput participantRegistrationStatusId(Long value) { put("participant_registration_status_id", value); return this; }

    public EventsPlaybookActivitiesSpecialEventInput participantRegistrationStatusId(long value) { put("participant_registration_status_id", value); return this; }

    /** Participant Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesSpecialEventInput participantWaiverStatusId(Long value) { put("participant_waiver_status_id", value); return this; }

    public EventsPlaybookActivitiesSpecialEventInput participantWaiverStatusId(long value) { put("participant_waiver_status_id", value); return this; }

    /** Organizer. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput organizer(String value) { put("organizer", value); return this; }

    /** Ticket Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput ticketConfirmationNumber(String value) { put("ticket_confirmation_number", value); return this; }

    /** Participation Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput participationInstructions(String value) { put("participation_instructions", value); return this; }

    /** Attire Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput attireRequirements(String value) { put("attire_requirements", value); return this; }

    /** Capacity Group Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput capacityGroupSize(String value) { put("capacity_group_size", value); return this; }

    /** Waiver Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput waiverRequired(Boolean value) { put("waiver_required", value); return this; }

    /** Waiver Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesSpecialEventInput waiverStatusId(Long value) { put("waiver_status_id", value); return this; }

    public EventsPlaybookActivitiesSpecialEventInput waiverStatusId(long value) { put("waiver_status_id", value); return this; }

    /** Eligibility Restrictions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput eligibilityRestrictions(String value) { put("eligibility_restrictions", value); return this; }

    /** Weather Dependent. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput weatherDependent(Boolean value) { put("weather_dependent", value); return this; }

    /** Contingency Plan. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput contingencyPlan(String value) { put("contingency_plan", value); return this; }

    /** Safety Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput safetyInstructions(String value) { put("safety_instructions", value); return this; }

    /** Emergency Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput emergencyContactName(String value) { put("emergency_contact_name", value); return this; }

    /** Emergency Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput emergencyContactPhone(String value) { put("emergency_contact_phone", value); return this; }

    /** On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput onSiteContactName(String value) { put("on_site_contact_name", value); return this; }

    /** On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput onSiteContactPhone(String value) { put("on_site_contact_phone", value); return this; }

    /** On Site Contact Email. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput onSiteContactEmail(String value) { put("on_site_contact_email", value); return this; }

    /** Report Checkin Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput reportCheckinTime(String value) { put("report_checkin_time", value); return this; }

    /** Meeting Checkin Point. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput meetingCheckinPoint(String value) { put("meeting_checkin_point", value); return this; }

    /** Participants Guests. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput participantsGuests(String value) { put("participants_guests", value); return this; }

    /** Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput admissionRegistrationRequired(Boolean value) { put("admission_registration_required", value); return this; }

    /** Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput admissionTicketRequired(Boolean value) { put("admission_ticket_required", value); return this; }

    /** Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput admissionInvitationRequired(Boolean value) { put("admission_invitation_required", value); return this; }

    /** Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput admissionCredentialRequired(Boolean value) { put("admission_credential_required", value); return this; }

    /** Registration Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesSpecialEventInput registrationStatusId(Long value) { put("registration_status_id", value); return this; }

    public EventsPlaybookActivitiesSpecialEventInput registrationStatusId(long value) { put("registration_status_id", value); return this; }

    /** Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput registrationDeadline(String value) { put("registration_deadline", value); return this; }

    /** Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput registrationDeadline(LocalDate value) { put("registration_deadline", value); return this; }

    /** Registration URL. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput registrationUrl(String value) { put("registration_url", value); return this; }

    /** Waiver Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput waiverDeadline(String value) { put("waiver_deadline", value); return this; }

    /** Waiver Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesSpecialEventInput waiverDeadline(LocalDate value) { put("waiver_deadline", value); return this; }

    /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput preparationRequirements(String value) { put("preparation_requirements", value); return this; }

    /** Floor Walk Exhibitors Areas. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput floorWalkExhibitorsAreas(String value) { put("floor_walk_exhibitors_areas", value); return this; }

    /** Floor Walk Visit Focus. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesSpecialEventInput floorWalkVisitFocus(String value) { put("floor_walk_visit_focus", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesSpecialEventInput clear(String name) { put(name, null); return this; }
}
