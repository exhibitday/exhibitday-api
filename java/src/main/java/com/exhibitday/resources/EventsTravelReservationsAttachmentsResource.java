// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsTravelReservationsAttachmentsListRequest;
import com.exhibitday.requests.EventsTravelReservationsAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events travel reservations attachments. */
public final class EventsTravelReservationsAttachmentsResource {
    private final Transport transport;

    EventsTravelReservationsAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Travel Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long travelReservationId) { return list(travelReservationId, new EventsTravelReservationsAttachmentsListRequest()); }

    /**
     * Retrieve Travel Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long travelReservationId, EventsTravelReservationsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("travel_reservation_id", travelReservationId);
        return transport.send(new Call("GET", "/v1/events/travel_reservations/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Travel Reservation General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long travelReservationId) { return listAll(travelReservationId, new EventsTravelReservationsAttachmentsListRequest()); }

    /**
     * Retrieve Travel Reservation General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long travelReservationId, EventsTravelReservationsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("travel_reservation_id", travelReservationId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/travel_reservations/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Travel Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsTravelReservationsAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Travel Reservation General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsTravelReservationsAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("travel_reservation_id", "file");
        return transport.send(new Call("POST", "/v1/events/travel_reservations/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove a Travel Reservation General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#delete-v1-events-travel_reservations-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/travel_reservations/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Travel Reservation General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/travel_reservations/attachments/download", Call.Retry.SAFE).query(query));
    }
}
