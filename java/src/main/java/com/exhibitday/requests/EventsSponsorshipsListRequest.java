// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.sponsorships.list. */
public final class EventsSponsorshipsListRequest extends RequestValues {
    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public EventsSponsorshipsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsSponsorshipsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** The most Sponsorships to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
    public EventsSponsorshipsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsSponsorshipsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching Sponsorships to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
    public EventsSponsorshipsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsSponsorshipsListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public EventsSponsorshipsListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsListRequest clear(String name) { put(name, null); return this; }
}
