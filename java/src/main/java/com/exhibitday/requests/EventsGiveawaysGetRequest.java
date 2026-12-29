// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.giveaways.get. */
public final class EventsGiveawaysGetRequest extends RequestValues {
    /** Whether to include record_revision in the response. */
    public EventsGiveawaysGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
