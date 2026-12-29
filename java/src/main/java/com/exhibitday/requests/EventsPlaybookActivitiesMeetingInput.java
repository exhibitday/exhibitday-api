// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesMeetingInput extends RequestValues {
    /** Meeting Format. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesMeetingInput meetingFormatId(Long value) { put("meeting_format_id", value); return this; }

    public EventsPlaybookActivitiesMeetingInput meetingFormatId(long value) { put("meeting_format_id", value); return this; }

    /** Organization. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMeetingInput organization(String value) { put("organization", value); return this; }

    /** Virtual Meeting URL. Optional text, up to 1000 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMeetingInput virtualMeetingUrl(String value) { put("virtual_meeting_url", value); return this; }

    /** Purpose. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesMeetingInput purpose(String value) { put("purpose", value); return this; }

    /** Agenda. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesMeetingInput agenda(String value) { put("agenda", value); return this; }

    /** Preparation Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesMeetingInput preparationRequirements(String value) { put("preparation_requirements", value); return this; }

    /** Desired Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesMeetingInput desiredOutcome(String value) { put("desired_outcome", value); return this; }

    /** Actual Outcome. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesMeetingInput actualOutcome(String value) { put("actual_outcome", value); return this; }

    /** Next Steps. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesMeetingInput nextSteps(String value) { put("next_steps", value); return this; }

    /** Follow Up Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMeetingInput followUpDate(String value) { put("follow_up_date", value); return this; }

    /** Follow Up Date. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMeetingInput followUpDate(LocalDate value) { put("follow_up_date", value); return this; }

    /** External Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesMeetingInput externalAttendees(String value) { put("external_attendees", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesMeetingInput clear(String name) { put(name, null); return this; }
}
