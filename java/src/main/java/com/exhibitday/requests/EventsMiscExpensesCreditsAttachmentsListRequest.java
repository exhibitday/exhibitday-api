// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.miscExpensesCredits.attachments.list. */
public final class EventsMiscExpensesCreditsAttachmentsListRequest extends RequestValues {
    /** The most File Attachments to return. */
    public EventsMiscExpensesCreditsAttachmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsMiscExpensesCreditsAttachmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching File Attachments to skip. */
    public EventsMiscExpensesCreditsAttachmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsMiscExpensesCreditsAttachmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsMiscExpensesCreditsAttachmentsListRequest clear(String name) { put(name, null); return this; }
}
