// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.get. */
public final class EventsGetRequest extends RequestValues {
    /** Set to true to include record_revision for a later Event update. */
    public EventsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
