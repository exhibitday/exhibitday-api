// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesRegistrationInput extends RequestValues {
    /** Credential Details. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesRegistrationInput credentialDetails(String value) { put("credential_details", value); return this; }

    /** Confirmation Number. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesRegistrationInput confirmationNumber(String value) { put("confirmation_number", value); return this; }

    /** Required Documents Items. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesRegistrationInput requiredDocumentsItems(String value) { put("required_documents_items", value); return this; }

    /** Escalation Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesRegistrationInput escalationContactName(String value) { put("escalation_contact_name", value); return this; }

    /** Escalation Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesRegistrationInput escalationContactPhone(String value) { put("escalation_contact_phone", value); return this; }

    /** Escalation Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesRegistrationInput escalationContactEmail(String value) { put("escalation_contact_email", value); return this; }

    /** Issue Notes. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesRegistrationInput issueNotes(String value) { put("issue_notes", value); return this; }

    /** Status. Check-in / Registration offers 6 Not Checked In, 7 Checked In and 12 Issue / Blocked. Other offers 1 Not Started, 2 In Progress, 11 Completed and 12 Issue / Blocked. Send a JSON integer from the current activity type's choices, or JSON null for no choice. */
    public EventsPlaybookActivitiesRegistrationInput statusId(Long value) { put("status_id", value); return this; }

    public EventsPlaybookActivitiesRegistrationInput statusId(long value) { put("status_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesRegistrationInput clear(String name) { put(name, null); return this; }
}
