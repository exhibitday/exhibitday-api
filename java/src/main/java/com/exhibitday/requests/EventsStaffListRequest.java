// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.staff.list. */
public final class EventsStaffListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public EventsStaffListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsStaffListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Return entries assigned to any of these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no user filter. Duplicate IDs collapse. */
    public EventsStaffListRequest filterByAttendeeUserIds(List<String> value) { put("filter_by_attendee_user_ids", value); return this; }

    /** The most registrations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
    public EventsStaffListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsStaffListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching registrations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
    public EventsStaffListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsStaffListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public EventsStaffListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsStaffListRequest clear(String name) { put(name, null); return this; }
}
