// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.sponsorships.attachments.upload. */
public final class EventsSponsorshipsAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Sponsorship, from Retrieve Sponsorships (GET /v1/events/sponsorships) or its add response. */
    public EventsSponsorshipsAttachmentsUploadRequest sponsorshipId(Long value) { put("sponsorship_id", value); return this; }

    public EventsSponsorshipsAttachmentsUploadRequest sponsorshipId(long value) { put("sponsorship_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsSponsorshipsAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsSponsorshipsAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
