// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsStaffInvoiceReplaceRequest;
import com.exhibitday.requests.EventsStaffInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events staff invoice. */
public final class EventsStaffInvoiceResource {
    private final Transport transport;

    EventsStaffInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Attendee / Registration Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long staffEntryId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("staff_entry_id", staffEntryId);
        return transport.download(new Call("GET", "/v1/events/staff/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Attendee / Registration Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsStaffInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Attendee / Registration Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsStaffInvoiceUploadRequest request, String idempotencyKey) {
        request.require("staff_entry_id", "file");
        return transport.send(new Call("POST", "/v1/events/staff/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Attendee / Registration Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#patch-v1-events-staff-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsStaffInvoiceReplaceRequest request) {
        request.require("staff_entry_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/staff/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Attendee / Registration Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#delete-v1-events-staff-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long staffEntryId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("staff_entry_id", staffEntryId);
        return transport.send(new Call("DELETE", "/v1/events/staff/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
