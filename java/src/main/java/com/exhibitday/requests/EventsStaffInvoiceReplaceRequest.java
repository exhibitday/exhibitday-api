// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.staff.invoice.replace. */
public final class EventsStaffInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Attendee / Registration record, from Retrieve Attendees / Registrations (GET /v1/events/staff) or its add response. */
    public EventsStaffInvoiceReplaceRequest staffEntryId(Long value) { put("staff_entry_id", value); return this; }

    public EventsStaffInvoiceReplaceRequest staffEntryId(long value) { put("staff_entry_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsStaffInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsStaffInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
