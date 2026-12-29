// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.sponsorships.invoice.replace. */
public final class EventsSponsorshipsInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
    public EventsSponsorshipsInvoiceReplaceRequest sponsorshipId(Long value) { put("sponsorship_id", value); return this; }

    public EventsSponsorshipsInvoiceReplaceRequest sponsorshipId(long value) { put("sponsorship_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsSponsorshipsInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
