// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.Shipment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsShipmentsInvoiceReplaceRequest;
import com.exhibitday.requests.EventsShipmentsInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events shipments invoice. */
public final class EventsShipmentsInvoiceResource {
    private final Transport transport;

    EventsShipmentsInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Shipment Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long shipmentId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("shipment_id", shipmentId);
        return transport.download(new Call("GET", "/v1/events/shipments/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Shipment Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#post-v1-events-shipments-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsShipmentsInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Shipment Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#post-v1-events-shipments-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsShipmentsInvoiceUploadRequest request, String idempotencyKey) {
        request.require("shipment_id", "file");
        return transport.send(new Call("POST", "/v1/events/shipments/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Shipment Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#patch-v1-events-shipments-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsShipmentsInvoiceReplaceRequest request) {
        request.require("shipment_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/shipments/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Shipment Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#delete-v1-events-shipments-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long shipmentId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("shipment_id", shipmentId);
        return transport.send(new Call("DELETE", "/v1/events/shipments/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
