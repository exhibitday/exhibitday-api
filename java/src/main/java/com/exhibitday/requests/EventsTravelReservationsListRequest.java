// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.travelReservations.list. */
public final class EventsTravelReservationsListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public EventsTravelReservationsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsTravelReservationsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
    public EventsTravelReservationsListRequest filterByTaggedUserIds(List<String> value) { put("filter_by_tagged_user_ids", value); return this; }

    /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
    public EventsTravelReservationsListRequest filterByTaggedUserIdsMatchType(String value) { put("filter_by_tagged_user_ids_match_type", value); return this; }

    /** The most Travel Reservations to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
    public EventsTravelReservationsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsTravelReservationsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching Travel Reservations to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
    public EventsTravelReservationsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsTravelReservationsListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public EventsTravelReservationsListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsListRequest clear(String name) { put(name, null); return this; }
}
