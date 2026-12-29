// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.TravelReservation;
import com.exhibitday.requests.EventsTravelReservationsCreateRequest;
import com.exhibitday.requests.EventsTravelReservationsGetRequest;
import com.exhibitday.requests.EventsTravelReservationsListRequest;
import com.exhibitday.requests.EventsTravelReservationsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events travel reservations. */
public final class EventsTravelReservationsResource {
    private final Transport transport;
    private final EventsTravelReservationsInvoiceResource invoice;
    private final EventsTravelReservationsAttachmentsResource attachments;

    EventsTravelReservationsResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsTravelReservationsInvoiceResource(transport);
        this.attachments = new EventsTravelReservationsAttachmentsResource(transport);
    }

    public EventsTravelReservationsInvoiceResource invoice() { return invoice; }

    public EventsTravelReservationsAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Travel Reservation by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-info">API reference</a>
     */
    public TravelReservation get(long id) { return get(id, new EventsTravelReservationsGetRequest()); }

    /**
     * Retrieve a Single Travel Reservation by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations-info">API reference</a>
     */
    public TravelReservation get(long id, EventsTravelReservationsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/travel_reservations/info", Call.Retry.SAFE).query(query), Transport.type(TravelReservation.class));
    }

    /**
     * Retrieve Travel Reservations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations">API reference</a>
     */
    public Page<TravelReservation> list() { return list(new EventsTravelReservationsListRequest()); }

    /**
     * Retrieve Travel Reservations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations">API reference</a>
     */
    public Page<TravelReservation> list(EventsTravelReservationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/travel_reservations", Call.Retry.SAFE).query(query), Transport.page(TravelReservation.class));
    }

    /**
     * Retrieve Travel Reservations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations">API reference</a>
     */
    public Iterable<TravelReservation> listAll() { return listAll(new EventsTravelReservationsListRequest()); }

    /**
     * Retrieve Travel Reservations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#get-v1-events-travel_reservations">API reference</a>
     */
    public Iterable<TravelReservation> listAll(EventsTravelReservationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<TravelReservation>>send(new Call("GET", "/v1/events/travel_reservations", Call.Retry.SAFE).query(values), Transport.page(TravelReservation.class)), query, 100);
    }

    /**
     * Add a Travel Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations">API reference</a>
     */
    public TravelReservation create(EventsTravelReservationsCreateRequest request) { return create(request, null); }

    /**
     * Add a Travel Reservation. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#post-v1-events-travel_reservations">API reference</a>
     */
    public TravelReservation create(EventsTravelReservationsCreateRequest request, String idempotencyKey) {
        request.require("event_id", "reservation_type_id");
        return transport.send(new Call("POST", "/v1/events/travel_reservations", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(TravelReservation.class));
    }

    /**
     * Update a Travel Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#patch-v1-events-travel_reservations">API reference</a>
     */
    public StatusResponse update(EventsTravelReservationsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/travel_reservations", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Travel Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=travel-reservations#delete-v1-events-travel_reservations">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/travel_reservations", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
