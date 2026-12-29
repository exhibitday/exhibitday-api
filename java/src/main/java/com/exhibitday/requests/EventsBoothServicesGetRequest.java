// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.boothServices.get. */
public final class EventsBoothServicesGetRequest extends RequestValues {
    /** Whether to include record_revision in the response. */
    public EventsBoothServicesGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
