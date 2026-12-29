// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.giveaways.invoice.upload. */
public final class EventsGiveawaysInvoiceUploadRequest extends RequestValues {
    /** Required. The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response. */
    public EventsGiveawaysInvoiceUploadRequest giveawayId(Long value) { put("giveaway_id", value); return this; }

    public EventsGiveawaysInvoiceUploadRequest giveawayId(long value) { put("giveaway_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsGiveawaysInvoiceUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysInvoiceUploadRequest clear(String name) { put(name, null); return this; }
}
