// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.objectives.list. */
public final class EventsObjectivesListRequest extends RequestValues {
    /** Only include Objectives from this Event. */
    public EventsObjectivesListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsObjectivesListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** The most Objectives to return. */
    public EventsObjectivesListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsObjectivesListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of Objectives to skip. */
    public EventsObjectivesListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsObjectivesListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsObjectivesListRequest clear(String name) { put(name, null); return this; }
}
