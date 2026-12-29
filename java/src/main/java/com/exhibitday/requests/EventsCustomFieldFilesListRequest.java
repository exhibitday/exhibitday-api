// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.customFieldFiles.list. */
public final class EventsCustomFieldFilesListRequest extends RequestValues {
    /** The most populated fields to return. Use a positive whole number; omit this parameter to return all readable matching fields. */
    public EventsCustomFieldFilesListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsCustomFieldFilesListRequest limit(long value) { put("$limit", value); return this; }

    /** How many results to skip. The default is zero. Use a nonnegative whole number. */
    public EventsCustomFieldFilesListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsCustomFieldFilesListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsCustomFieldFilesListRequest clear(String name) { put(name, null); return this; }
}
