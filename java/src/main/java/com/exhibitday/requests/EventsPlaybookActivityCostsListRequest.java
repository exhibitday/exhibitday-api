// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.playbookActivityCosts.list. */
public final class EventsPlaybookActivityCostsListRequest extends RequestValues {
    /** Optional: only list the costs of this Playbook activity in that Event. */
    public EventsPlaybookActivityCostsListRequest filterByPlaybookActivityId(Long value) { put("filter_by_playbook_activity_id", value); return this; }

    public EventsPlaybookActivityCostsListRequest filterByPlaybookActivityId(long value) { put("filter_by_playbook_activity_id", value); return this; }

    /** The most records to return, as a positive whole number. Omit for all remaining records. */
    public EventsPlaybookActivityCostsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsPlaybookActivityCostsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many records to skip: a whole number of 0 or more; 0 by default. */
    public EventsPlaybookActivityCostsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsPlaybookActivityCostsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivityCostsListRequest clear(String name) { put(name, null); return this; }
}
