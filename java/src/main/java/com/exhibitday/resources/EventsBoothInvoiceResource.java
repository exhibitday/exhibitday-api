// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsBoothInvoiceReplaceRequest;
import com.exhibitday.requests.EventsBoothInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events booth invoice. */
public final class EventsBoothInvoiceResource {
    private final Transport transport;

    EventsBoothInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Booth Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-booth-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long eventId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        return transport.download(new Call("GET", "/v1/events/booth/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Booth Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-booth-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsBoothInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Booth Reservation Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-booth-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsBoothInvoiceUploadRequest request, String idempotencyKey) {
        request.require("event_id", "file");
        return transport.send(new Call("POST", "/v1/events/booth/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Booth Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-booth-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsBoothInvoiceReplaceRequest request) {
        request.require("event_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/booth/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Booth Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-booth-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long eventId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        return transport.send(new Call("DELETE", "/v1/events/booth/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
