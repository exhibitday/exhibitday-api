// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.dates.list. */
public final class EventsDatesListRequest extends RequestValues {
    /** The Dates and Hours group to retrieve. Omit or leave blank to return every group, including empty groups. */
    public EventsDatesListRequest filterByDateTypeId(Long value) { put("filter_by_date_type_id", value); return this; }

    public EventsDatesListRequest filterByDateTypeId(long value) { put("filter_by_date_type_id", value); return this; }

    /** The most Dates and Hours groups to return. */
    public EventsDatesListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsDatesListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching groups to skip. */
    public EventsDatesListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsDatesListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to true to include a record_revision on each returned group. */
    public EventsDatesListRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsDatesListRequest clear(String name) { put(name, null); return this; }
}
