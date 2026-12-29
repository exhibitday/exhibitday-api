// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsBoothServicesInvoiceReplaceRequest;
import com.exhibitday.requests.EventsBoothServicesInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events booth services invoice. */
public final class EventsBoothServicesInvoiceResource {
    private final Transport transport;

    EventsBoothServicesInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Booth Service Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long boothServiceId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("booth_service_id", boothServiceId);
        return transport.download(new Call("GET", "/v1/events/booth_services/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Booth Service Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#post-v1-events-booth_services-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsBoothServicesInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Booth Service Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#post-v1-events-booth_services-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsBoothServicesInvoiceUploadRequest request, String idempotencyKey) {
        request.require("booth_service_id", "file");
        return transport.send(new Call("POST", "/v1/events/booth_services/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Booth Service Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#patch-v1-events-booth_services-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsBoothServicesInvoiceReplaceRequest request) {
        request.require("booth_service_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/booth_services/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Booth Service Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#delete-v1-events-booth_services-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long boothServiceId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("booth_service_id", boothServiceId);
        return transport.send(new Call("DELETE", "/v1/events/booth_services/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
