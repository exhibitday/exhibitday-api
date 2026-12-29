// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.staff.attachments.upload. */
public final class EventsStaffAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response. */
    public EventsStaffAttachmentsUploadRequest staffEntryId(Long value) { put("staff_entry_id", value); return this; }

    public EventsStaffAttachmentsUploadRequest staffEntryId(long value) { put("staff_entry_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsStaffAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsStaffAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsStaffAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
