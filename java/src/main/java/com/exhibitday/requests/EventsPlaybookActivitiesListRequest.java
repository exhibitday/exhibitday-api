// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.playbookActivities.list. */
public final class EventsPlaybookActivitiesListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public EventsPlaybookActivitiesListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsPlaybookActivitiesListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
    public EventsPlaybookActivitiesListRequest filterByTaggedUserIds(List<String> value) { put("filter_by_tagged_user_ids", value); return this; }

    /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
    public EventsPlaybookActivitiesListRequest filterByTaggedUserIdsMatchType(String value) { put("filter_by_tagged_user_ids_match_type", value); return this; }

    /** The most records to return, as a positive whole number. Omit for all remaining records. */
    public EventsPlaybookActivitiesListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsPlaybookActivitiesListRequest limit(long value) { put("$limit", value); return this; }

    /** How many records to skip: a whole number of 0 or more; 0 by default. */
    public EventsPlaybookActivitiesListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsPlaybookActivitiesListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesListRequest clear(String name) { put(name, null); return this; }
}
