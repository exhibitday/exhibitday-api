// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Giveaway;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsGiveawaysCreateRequest;
import com.exhibitday.requests.EventsGiveawaysGetRequest;
import com.exhibitday.requests.EventsGiveawaysListRequest;
import com.exhibitday.requests.EventsGiveawaysUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events giveaways. */
public final class EventsGiveawaysResource {
    private final Transport transport;
    private final EventsGiveawaysInvoiceResource invoice;
    private final EventsGiveawaysAttachmentsResource attachments;

    EventsGiveawaysResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsGiveawaysInvoiceResource(transport);
        this.attachments = new EventsGiveawaysAttachmentsResource(transport);
    }

    public EventsGiveawaysInvoiceResource invoice() { return invoice; }

    public EventsGiveawaysAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Giveaway by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-info">API reference</a>
     */
    public Giveaway get(long id) { return get(id, new EventsGiveawaysGetRequest()); }

    /**
     * Retrieve a Single Giveaway by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-info">API reference</a>
     */
    public Giveaway get(long id, EventsGiveawaysGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/giveaways/info", Call.Retry.SAFE).query(query), Transport.type(Giveaway.class));
    }

    /**
     * Retrieve Giveaways.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways">API reference</a>
     */
    public Page<Giveaway> list() { return list(new EventsGiveawaysListRequest()); }

    /**
     * Retrieve Giveaways.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways">API reference</a>
     */
    public Page<Giveaway> list(EventsGiveawaysListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/giveaways", Call.Retry.SAFE).query(query), Transport.page(Giveaway.class));
    }

    /**
     * Retrieve Giveaways. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways">API reference</a>
     */
    public Iterable<Giveaway> listAll() { return listAll(new EventsGiveawaysListRequest()); }

    /**
     * Retrieve Giveaways. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways">API reference</a>
     */
    public Iterable<Giveaway> listAll(EventsGiveawaysListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Giveaway>>send(new Call("GET", "/v1/events/giveaways", Call.Retry.SAFE).query(values), Transport.page(Giveaway.class)), query, 100);
    }

    /**
     * Add a Giveaway.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways">API reference</a>
     */
    public Giveaway create(EventsGiveawaysCreateRequest request) { return create(request, null); }

    /**
     * Add a Giveaway. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways">API reference</a>
     */
    public Giveaway create(EventsGiveawaysCreateRequest request, String idempotencyKey) {
        request.require("event_id", "name");
        return transport.send(new Call("POST", "/v1/events/giveaways", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Giveaway.class));
    }

    /**
     * Update a Giveaway.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#patch-v1-events-giveaways">API reference</a>
     */
    public StatusResponse update(EventsGiveawaysUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/giveaways", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Giveaway.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#delete-v1-events-giveaways">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/giveaways", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
