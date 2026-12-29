// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Cost;
import com.exhibitday.models.PlaybookActivityCost;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsPlaybookActivityCostsCreateRequest;
import com.exhibitday.requests.EventsPlaybookActivityCostsGetRequest;
import com.exhibitday.requests.EventsPlaybookActivityCostsListRequest;
import com.exhibitday.requests.EventsPlaybookActivityCostsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events playbook activity costs. */
public final class EventsPlaybookActivityCostsResource {
    private final Transport transport;
    private final EventsPlaybookActivityCostsInvoiceResource invoice;

    EventsPlaybookActivityCostsResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsPlaybookActivityCostsInvoiceResource(transport);
    }

    public EventsPlaybookActivityCostsInvoiceResource invoice() { return invoice; }

    /**
     * Retrieve a Single Playbook Cost by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs-info">API reference</a>
     */
    public PlaybookActivityCost get(long id) { return get(id, new EventsPlaybookActivityCostsGetRequest()); }

    /**
     * Retrieve a Single Playbook Cost by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs-info">API reference</a>
     */
    public PlaybookActivityCost get(long id, EventsPlaybookActivityCostsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/playbook_activity_costs/info", Call.Retry.SAFE).query(query), Transport.type(PlaybookActivityCost.class));
    }

    /**
     * Retrieve Playbook Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs">API reference</a>
     */
    public Page<PlaybookActivityCost> list(long filterByEventId) { return list(filterByEventId, new EventsPlaybookActivityCostsListRequest()); }

    /**
     * Retrieve Playbook Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs">API reference</a>
     */
    public Page<PlaybookActivityCost> list(long filterByEventId, EventsPlaybookActivityCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("filter_by_event_id", filterByEventId);
        return transport.send(new Call("GET", "/v1/events/playbook_activity_costs", Call.Retry.SAFE).query(query), Transport.page(PlaybookActivityCost.class));
    }

    /**
     * Retrieve Playbook Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs">API reference</a>
     */
    public Iterable<PlaybookActivityCost> listAll(long filterByEventId) { return listAll(filterByEventId, new EventsPlaybookActivityCostsListRequest()); }

    /**
     * Retrieve Playbook Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs">API reference</a>
     */
    public Iterable<PlaybookActivityCost> listAll(long filterByEventId, EventsPlaybookActivityCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("filter_by_event_id", filterByEventId);
        return Transport.pages(values -> transport.<Page<PlaybookActivityCost>>send(new Call("GET", "/v1/events/playbook_activity_costs", Call.Retry.SAFE).query(values), Transport.page(PlaybookActivityCost.class)), query, 100);
    }

    /**
     * Add a Playbook Cost.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activity_costs">API reference</a>
     */
    public PlaybookActivityCost create(EventsPlaybookActivityCostsCreateRequest request) { return create(request, null); }

    /**
     * Add a Playbook Cost. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activity_costs">API reference</a>
     */
    public PlaybookActivityCost create(EventsPlaybookActivityCostsCreateRequest request, String idempotencyKey) {
        request.require("playbook_activity_id", "description");
        return transport.send(new Call("POST", "/v1/events/playbook_activity_costs", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(PlaybookActivityCost.class));
    }

    /**
     * Update a Playbook Cost.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#patch-v1-events-playbook_activity_costs">API reference</a>
     */
    public StatusResponse update(EventsPlaybookActivityCostsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/playbook_activity_costs", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Playbook Cost.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#delete-v1-events-playbook_activity_costs">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/playbook_activity_costs", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
