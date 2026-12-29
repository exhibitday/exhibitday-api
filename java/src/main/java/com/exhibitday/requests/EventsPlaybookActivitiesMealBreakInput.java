// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesMealBreakInput extends RequestValues {
    /** Purpose. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesMealBreakInput purposeId(Long value) { put("purpose_id", value); return this; }

    public EventsPlaybookActivitiesMealBreakInput purposeId(long value) { put("purpose_id", value); return this; }

    /** Host Or Sponsor. Optional text, up to 300 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput hostOrSponsor(String value) { put("host_or_sponsor", value); return this; }

    /** Reservation Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesMealBreakInput reservationStatusId(Long value) { put("reservation_status_id", value); return this; }

    public EventsPlaybookActivitiesMealBreakInput reservationStatusId(long value) { put("reservation_status_id", value); return this; }

    /** Reservation Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput reservationName(String value) { put("reservation_name", value); return this; }

    /** Reservation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput reservationNumber(String value) { put("reservation_number", value); return this; }

    /** Party Size. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput partySize(String value) { put("party_size", value); return this; }

    /** Dietary Requirements. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesMealBreakInput dietaryRequirements(String value) { put("dietary_requirements", value); return this; }

    /** Restaurant Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput restaurantContactName(String value) { put("restaurant_contact_name", value); return this; }

    /** Restaurant Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput restaurantContactPhone(String value) { put("restaurant_contact_phone", value); return this; }

    /** Seating Arrangement. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesMealBreakInput seatingArrangementId(Long value) { put("seating_arrangement_id", value); return this; }

    public EventsPlaybookActivitiesMealBreakInput seatingArrangementId(long value) { put("seating_arrangement_id", value); return this; }

    /** Guests Attendees. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesMealBreakInput guestsAttendees(String value) { put("guests_attendees", value); return this; }

    /** Reservation Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput reservationDeadline(String value) { put("reservation_deadline", value); return this; }

    /** Reservation Deadline. Use YYYY-MM-DD, without a time or time zone. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesMealBreakInput reservationDeadline(LocalDate value) { put("reservation_deadline", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesMealBreakInput clear(String name) { put(name, null); return this; }
}
