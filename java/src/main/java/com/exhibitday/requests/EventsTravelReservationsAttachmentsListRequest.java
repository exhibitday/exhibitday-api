// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.travelReservations.attachments.list. */
public final class EventsTravelReservationsAttachmentsListRequest extends RequestValues {
    /** The most File Attachments to return. */
    public EventsTravelReservationsAttachmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsTravelReservationsAttachmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching File Attachments to skip. */
    public EventsTravelReservationsAttachmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsTravelReservationsAttachmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsAttachmentsListRequest clear(String name) { put(name, null); return this; }
}
