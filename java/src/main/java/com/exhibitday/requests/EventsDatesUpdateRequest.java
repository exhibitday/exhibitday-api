// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.dates.update. */
public final class EventsDatesUpdateRequest extends RequestValues {
    /** Required. The ID of the Event whose dates you want to update. */
    public EventsDatesUpdateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsDatesUpdateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The Dates and Hours group whose schedule is replaced. Other groups stay unchanged. */
    public EventsDatesUpdateRequest dateTypeId(Long value) { put("date_type_id", value); return this; }

    public EventsDatesUpdateRequest dateTypeId(long value) { put("date_type_id", value); return this; }

    /** The complete list of dates and hours to keep in this group. */
    public EventsDatesUpdateRequest dates(List<EventsDatesDatesInputItem> value) { put("dates", value); return this; }

    /** The record_revision from your last read. Send it to avoid overwriting a later change. */
    public EventsDatesUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsDatesUpdateRequest clear(String name) { put(name, null); return this; }
}
