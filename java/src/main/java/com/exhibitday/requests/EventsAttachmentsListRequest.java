// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.attachments.list. */
public final class EventsAttachmentsListRequest extends RequestValues {
    /** The most files to return (a whole number of 1 or more). Leave this out to return all matching files. */
    public EventsAttachmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsAttachmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many files to skip before the first result (a whole number of 0 or more). Use this with $limit to read the next page. */
    public EventsAttachmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsAttachmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Send true to include only files marked as invoices, or false to include only the other general files. Omit this option or leave it blank to include both kinds. Files marked as invoices need financial access; without it they are left out before paging and counts. */
    public EventsAttachmentsListRequest filterByIsInvoice(Boolean value) { put("filter_by_is_invoice", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsAttachmentsListRequest clear(String name) { put(name, null); return this; }
}
