// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Shipment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsShipmentsCreateRequest;
import com.exhibitday.requests.EventsShipmentsGetRequest;
import com.exhibitday.requests.EventsShipmentsListRequest;
import com.exhibitday.requests.EventsShipmentsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events shipments. */
public final class EventsShipmentsResource {
    private final Transport transport;
    private final EventsShipmentsInvoiceResource invoice;
    private final EventsShipmentsAttachmentsResource attachments;

    EventsShipmentsResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsShipmentsInvoiceResource(transport);
        this.attachments = new EventsShipmentsAttachmentsResource(transport);
    }

    public EventsShipmentsInvoiceResource invoice() { return invoice; }

    public EventsShipmentsAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Shipment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments-info">API reference</a>
     */
    public Shipment get(long id) { return get(id, new EventsShipmentsGetRequest()); }

    /**
     * Retrieve a Single Shipment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments-info">API reference</a>
     */
    public Shipment get(long id, EventsShipmentsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/shipments/info", Call.Retry.SAFE).query(query), Transport.type(Shipment.class));
    }

    /**
     * Retrieve Shipments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments">API reference</a>
     */
    public Page<Shipment> list() { return list(new EventsShipmentsListRequest()); }

    /**
     * Retrieve Shipments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments">API reference</a>
     */
    public Page<Shipment> list(EventsShipmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/shipments", Call.Retry.SAFE).query(query), Transport.page(Shipment.class));
    }

    /**
     * Retrieve Shipments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments">API reference</a>
     */
    public Iterable<Shipment> listAll() { return listAll(new EventsShipmentsListRequest()); }

    /**
     * Retrieve Shipments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#get-v1-events-shipments">API reference</a>
     */
    public Iterable<Shipment> listAll(EventsShipmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Shipment>>send(new Call("GET", "/v1/events/shipments", Call.Retry.SAFE).query(values), Transport.page(Shipment.class)), query, 100);
    }

    /**
     * Add a Shipment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#post-v1-events-shipments">API reference</a>
     */
    public Shipment create(EventsShipmentsCreateRequest request) { return create(request, null); }

    /**
     * Add a Shipment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#post-v1-events-shipments">API reference</a>
     */
    public Shipment create(EventsShipmentsCreateRequest request, String idempotencyKey) {
        request.require("event_id", "name");
        return transport.send(new Call("POST", "/v1/events/shipments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Shipment.class));
    }

    /**
     * Update a Shipment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#patch-v1-events-shipments">API reference</a>
     */
    public StatusResponse update(EventsShipmentsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/shipments", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Shipment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=shipments#delete-v1-events-shipments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/shipments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
