// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.giveaways.list. */
public final class EventsGiveawaysListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public EventsGiveawaysListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsGiveawaysListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** The most Giveaways to return: a whole number of 1 or more. Omit it for all remaining matches; a blank value or null is refused, so leave the parameter out instead. */
    public EventsGiveawaysListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsGiveawaysListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching Giveaways to skip: a whole number of 0 or more. Default: 0. A blank value or null is refused. */
    public EventsGiveawaysListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsGiveawaysListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public EventsGiveawaysListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysListRequest clear(String name) { put(name, null); return this; }
}
