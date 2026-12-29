// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.attachments.upload. */
public final class EventsAttachmentsUploadRequest extends RequestValues {
    /** Required. The id of the event whose files you would like to retrieve or add to. The Event must belong to your workspace. */
    public EventsAttachmentsUploadRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsAttachmentsUploadRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The file to attach. Send exactly one complete multipart/form-data part named file. The file size, extension and complete request limits shown here apply. */
    public EventsAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. A description of this attachment, just like the required Description field in the Event's Attachments tab. Surrounding spaces are ignored. The description must contain 1 to 70 characters; a missing, blank or longer description is refused without adding a file. */
    public EventsAttachmentsUploadRequest description(String value) { put("description", value); return this; }

    /** Send true to mark this file as an invoice, or false to upload it as an ordinary file. The default is false when omitted or blank. Current financial invoice access is required for an invoice file. This does not attach a file to any individual cost or change payment details. */
    public EventsAttachmentsUploadRequest isInvoice(Boolean value) { put("is_invoice", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
