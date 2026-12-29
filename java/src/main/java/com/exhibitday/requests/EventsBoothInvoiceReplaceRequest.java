// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.boothInvoice.replace. */
public final class EventsBoothInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsBoothInvoiceReplaceRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsBoothInvoiceReplaceRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsBoothInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
