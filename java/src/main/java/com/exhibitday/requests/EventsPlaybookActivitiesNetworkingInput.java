// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesNetworkingInput extends RequestValues {
    /** Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput hostOrSponsor(String value) { put("host_or_sponsor", value); return this; }

    /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesNetworkingInput preparationRequirements(String value) { put("preparation_requirements", value); return this; }

    /** RSVP Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesNetworkingInput rsvpStatusId(Long value) { put("rsvp_status_id", value); return this; }

    public EventsPlaybookActivitiesNetworkingInput rsvpStatusId(long value) { put("rsvp_status_id", value); return this; }

    /** Access Level. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesNetworkingInput accessLevelId(Long value) { put("access_level_id", value); return this; }

    public EventsPlaybookActivitiesNetworkingInput accessLevelId(long value) { put("access_level_id", value); return this; }

    /** Attendance Priority. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesNetworkingInput attendancePriorityId(Long value) { put("attendance_priority_id", value); return this; }

    public EventsPlaybookActivitiesNetworkingInput attendancePriorityId(long value) { put("attendance_priority_id", value); return this; }

    /** Internal Objective. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesNetworkingInput internalObjective(String value) { put("internal_objective", value); return this; }

    /** Invited Audience. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesNetworkingInput invitedAudience(String value) { put("invited_audience", value); return this; }

    /** Dress Code. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesNetworkingInput dressCodeId(Long value) { put("dress_code_id", value); return this; }

    public EventsPlaybookActivitiesNetworkingInput dressCodeId(long value) { put("dress_code_id", value); return this; }

    /** Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput confirmationNumber(String value) { put("confirmation_number", value); return this; }

    /** Guest Allowance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput guestAllowance(String value) { put("guest_allowance", value); return this; }

    /** Meeting Point. Optional text, up to 500 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput meetingPoint(String value) { put("meeting_point", value); return this; }

    /** RSVP Registration URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput rsvpRegistrationUrl(String value) { put("rsvp_registration_url", value); return this; }

    /** Expected Attendance. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput expectedAttendance(String value) { put("expected_attendance", value); return this; }

    /** Team Meet Up Time. Use a time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput teamMeetUpTime(String value) { put("team_meet_up_time", value); return this; }

    /** Admission Registration Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput admissionRegistrationRequired(Boolean value) { put("admission_registration_required", value); return this; }

    /** Admission Ticket Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput admissionTicketRequired(Boolean value) { put("admission_ticket_required", value); return this; }

    /** Admission Invitation Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput admissionInvitationRequired(Boolean value) { put("admission_invitation_required", value); return this; }

    /** Admission Credential Required. Use true for Yes, false for No, or JSON null for unanswered. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput admissionCredentialRequired(Boolean value) { put("admission_credential_required", value); return this; }

    /** Rsvp Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput rsvpRegistrationDeadline(String value) { put("rsvp_registration_deadline", value); return this; }

    /** Rsvp Registration Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesNetworkingInput rsvpRegistrationDeadline(LocalDate value) { put("rsvp_registration_deadline", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesNetworkingInput clear(String name) { put(name, null); return this; }
}
