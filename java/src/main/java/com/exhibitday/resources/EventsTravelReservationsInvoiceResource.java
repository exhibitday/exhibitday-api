// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsTravelReservationsInvoiceReplaceRequest;
import com.exhibitday.requests.EventsTravelReservationsInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events travel reservations invoice. */
public final class EventsTravelReservationsInvoiceResource {
    private final Transport transport;

    EventsTravelReservationsInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Travel Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long travelReservationId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("travel_reservation_id", travelReservationId);
        return transport.download(new Call("GET", "/v1/events/travel_reservations/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Travel Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsTravelReservationsInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Travel Reservation Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsTravelReservationsInvoiceUploadRequest request, String idempotencyKey) {
        request.require("travel_reservation_id", "file");
        return transport.send(new Call("POST", "/v1/events/travel_reservations/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Travel Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#patch-v1-events-travel_reservations-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsTravelReservationsInvoiceReplaceRequest request) {
        request.require("travel_reservation_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/travel_reservations/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Travel Reservation Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#delete-v1-events-travel_reservations-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long travelReservationId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("travel_reservation_id", travelReservationId);
        return transport.send(new Call("DELETE", "/v1/events/travel_reservations/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
