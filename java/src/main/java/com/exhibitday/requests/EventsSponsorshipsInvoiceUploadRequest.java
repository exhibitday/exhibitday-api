// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.sponsorships.invoice.upload. */
public final class EventsSponsorshipsInvoiceUploadRequest extends RequestValues {
    /** Required. The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
    public EventsSponsorshipsInvoiceUploadRequest sponsorshipId(Long value) { put("sponsorship_id", value); return this; }

    public EventsSponsorshipsInvoiceUploadRequest sponsorshipId(long value) { put("sponsorship_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsSponsorshipsInvoiceUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsInvoiceUploadRequest clear(String name) { put(name, null); return this; }
}
