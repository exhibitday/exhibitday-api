// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.sections.list. */
public final class TasksSectionsListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public TasksSectionsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public TasksSectionsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** The most sections to return, as a positive whole number. Leave this out for all remaining sections. */
    public TasksSectionsListRequest limit(Long value) { put("$limit", value); return this; }

    public TasksSectionsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many sections to skip: 0 or more, with 0 as the default. */
    public TasksSectionsListRequest offset(Long value) { put("$offset", value); return this; }

    public TasksSectionsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksSectionsListRequest clear(String name) { put(name, null); return this; }
}
