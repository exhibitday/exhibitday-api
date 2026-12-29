// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.BoothService;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsBoothServicesCreateRequest;
import com.exhibitday.requests.EventsBoothServicesGetRequest;
import com.exhibitday.requests.EventsBoothServicesListRequest;
import com.exhibitday.requests.EventsBoothServicesUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events booth services. */
public final class EventsBoothServicesResource {
    private final Transport transport;
    private final EventsBoothServicesInvoiceResource invoice;
    private final EventsBoothServicesAttachmentsResource attachments;

    EventsBoothServicesResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsBoothServicesInvoiceResource(transport);
        this.attachments = new EventsBoothServicesAttachmentsResource(transport);
    }

    public EventsBoothServicesInvoiceResource invoice() { return invoice; }

    public EventsBoothServicesAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Booth Service by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services-info">API reference</a>
     */
    public BoothService get(long id) { return get(id, new EventsBoothServicesGetRequest()); }

    /**
     * Retrieve a Single Booth Service by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services-info">API reference</a>
     */
    public BoothService get(long id, EventsBoothServicesGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/booth_services/info", Call.Retry.SAFE).query(query), Transport.type(BoothService.class));
    }

    /**
     * Retrieve Booth Services.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services">API reference</a>
     */
    public Page<BoothService> list() { return list(new EventsBoothServicesListRequest()); }

    /**
     * Retrieve Booth Services.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services">API reference</a>
     */
    public Page<BoothService> list(EventsBoothServicesListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/booth_services", Call.Retry.SAFE).query(query), Transport.page(BoothService.class));
    }

    /**
     * Retrieve Booth Services. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services">API reference</a>
     */
    public Iterable<BoothService> listAll() { return listAll(new EventsBoothServicesListRequest()); }

    /**
     * Retrieve Booth Services. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#get-v1-events-booth_services">API reference</a>
     */
    public Iterable<BoothService> listAll(EventsBoothServicesListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<BoothService>>send(new Call("GET", "/v1/events/booth_services", Call.Retry.SAFE).query(values), Transport.page(BoothService.class)), query, 100);
    }

    /**
     * Add a Booth Service.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#post-v1-events-booth_services">API reference</a>
     */
    public BoothService create(EventsBoothServicesCreateRequest request) { return create(request, null); }

    /**
     * Add a Booth Service. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#post-v1-events-booth_services">API reference</a>
     */
    public BoothService create(EventsBoothServicesCreateRequest request, String idempotencyKey) {
        request.require("event_id", "booth_service_type_id", "acquisition_status_id");
        return transport.send(new Call("POST", "/v1/events/booth_services", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(BoothService.class));
    }

    /**
     * Update a Booth Service.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#patch-v1-events-booth_services">API reference</a>
     */
    public StatusResponse update(EventsBoothServicesUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/booth_services", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Booth Service.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=booth-services#delete-v1-events-booth_services">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/booth_services", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
