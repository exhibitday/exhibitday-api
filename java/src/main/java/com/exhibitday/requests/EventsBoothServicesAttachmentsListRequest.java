// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.boothServices.attachments.list. */
public final class EventsBoothServicesAttachmentsListRequest extends RequestValues {
    /** The most File Attachments to return. */
    public EventsBoothServicesAttachmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsBoothServicesAttachmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching File Attachments to skip. */
    public EventsBoothServicesAttachmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsBoothServicesAttachmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesAttachmentsListRequest clear(String name) { put(name, null); return this; }
}
