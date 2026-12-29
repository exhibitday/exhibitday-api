// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.objectives.get. */
public final class EventsObjectivesGetRequest extends RequestValues {
    /** Whether to include a record_revision for a later update. */
    public EventsObjectivesGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
