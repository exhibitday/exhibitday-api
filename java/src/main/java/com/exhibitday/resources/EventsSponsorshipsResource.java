// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Sponsorship;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsSponsorshipsCreateRequest;
import com.exhibitday.requests.EventsSponsorshipsGetRequest;
import com.exhibitday.requests.EventsSponsorshipsListRequest;
import com.exhibitday.requests.EventsSponsorshipsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events sponsorships. */
public final class EventsSponsorshipsResource {
    private final Transport transport;
    private final EventsSponsorshipsInvoiceResource invoice;
    private final EventsSponsorshipsAttachmentsResource attachments;

    EventsSponsorshipsResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsSponsorshipsInvoiceResource(transport);
        this.attachments = new EventsSponsorshipsAttachmentsResource(transport);
    }

    public EventsSponsorshipsInvoiceResource invoice() { return invoice; }

    public EventsSponsorshipsAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Sponsorship by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-info">API reference</a>
     */
    public Sponsorship get(long id) { return get(id, new EventsSponsorshipsGetRequest()); }

    /**
     * Retrieve a Single Sponsorship by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-info">API reference</a>
     */
    public Sponsorship get(long id, EventsSponsorshipsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/sponsorships/info", Call.Retry.SAFE).query(query), Transport.type(Sponsorship.class));
    }

    /**
     * Retrieve Sponsorships.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships">API reference</a>
     */
    public Page<Sponsorship> list() { return list(new EventsSponsorshipsListRequest()); }

    /**
     * Retrieve Sponsorships.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships">API reference</a>
     */
    public Page<Sponsorship> list(EventsSponsorshipsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/sponsorships", Call.Retry.SAFE).query(query), Transport.page(Sponsorship.class));
    }

    /**
     * Retrieve Sponsorships. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships">API reference</a>
     */
    public Iterable<Sponsorship> listAll() { return listAll(new EventsSponsorshipsListRequest()); }

    /**
     * Retrieve Sponsorships. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships">API reference</a>
     */
    public Iterable<Sponsorship> listAll(EventsSponsorshipsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Sponsorship>>send(new Call("GET", "/v1/events/sponsorships", Call.Retry.SAFE).query(values), Transport.page(Sponsorship.class)), query, 100);
    }

    /**
     * Add a Sponsorship.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships">API reference</a>
     */
    public Sponsorship create(EventsSponsorshipsCreateRequest request) { return create(request, null); }

    /**
     * Add a Sponsorship. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships">API reference</a>
     */
    public Sponsorship create(EventsSponsorshipsCreateRequest request, String idempotencyKey) {
        request.require("event_id", "name");
        return transport.send(new Call("POST", "/v1/events/sponsorships", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Sponsorship.class));
    }

    /**
     * Update a Sponsorship.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#patch-v1-events-sponsorships">API reference</a>
     */
    public StatusResponse update(EventsSponsorshipsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/sponsorships", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Sponsorship.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#delete-v1-events-sponsorships">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/sponsorships", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
