// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.giveaways.attachments.list. */
public final class EventsGiveawaysAttachmentsListRequest extends RequestValues {
    /** The most File Attachments to return. */
    public EventsGiveawaysAttachmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsGiveawaysAttachmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching File Attachments to skip. */
    public EventsGiveawaysAttachmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsGiveawaysAttachmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysAttachmentsListRequest clear(String name) { put(name, null); return this; }
}
