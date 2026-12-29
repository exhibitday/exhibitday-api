// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.miscExpensesCredits.get. */
public final class EventsMiscExpensesCreditsGetRequest extends RequestValues {
    /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
    public EventsMiscExpensesCreditsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
