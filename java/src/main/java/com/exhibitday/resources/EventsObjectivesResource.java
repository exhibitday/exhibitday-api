// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.ObjectiveEntry;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsObjectivesCreateRequest;
import com.exhibitday.requests.EventsObjectivesGetRequest;
import com.exhibitday.requests.EventsObjectivesListRequest;
import com.exhibitday.requests.EventsObjectivesUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events objectives. */
public final class EventsObjectivesResource {
    private final Transport transport;

    EventsObjectivesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Event Objective by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives-info">API reference</a>
     */
    public ObjectiveEntry get(long id) { return get(id, new EventsObjectivesGetRequest()); }

    /**
     * Retrieve a Single Event Objective by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives-info">API reference</a>
     */
    public ObjectiveEntry get(long id, EventsObjectivesGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/objectives/info", Call.Retry.SAFE).query(query), Transport.type(ObjectiveEntry.class));
    }

    /**
     * Retrieve Event Objectives.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives">API reference</a>
     */
    public Page<ObjectiveEntry> list() { return list(new EventsObjectivesListRequest()); }

    /**
     * Retrieve Event Objectives.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives">API reference</a>
     */
    public Page<ObjectiveEntry> list(EventsObjectivesListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/objectives", Call.Retry.SAFE).query(query), Transport.page(ObjectiveEntry.class));
    }

    /**
     * Retrieve Event Objectives. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives">API reference</a>
     */
    public Iterable<ObjectiveEntry> listAll() { return listAll(new EventsObjectivesListRequest()); }

    /**
     * Retrieve Event Objectives. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#get-v1-events-objectives">API reference</a>
     */
    public Iterable<ObjectiveEntry> listAll(EventsObjectivesListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<ObjectiveEntry>>send(new Call("GET", "/v1/events/objectives", Call.Retry.SAFE).query(values), Transport.page(ObjectiveEntry.class)), query, 100);
    }

    /**
     * Add an Event Objective.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#post-v1-events-objectives">API reference</a>
     */
    public ObjectiveEntry create(EventsObjectivesCreateRequest request) { return create(request, null); }

    /**
     * Add an Event Objective. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#post-v1-events-objectives">API reference</a>
     */
    public ObjectiveEntry create(EventsObjectivesCreateRequest request, String idempotencyKey) {
        request.require("event_id", "objective_type_id");
        return transport.send(new Call("POST", "/v1/events/objectives", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ObjectiveEntry.class));
    }

    /**
     * Update an Event Objective.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#patch-v1-events-objectives">API reference</a>
     */
    public StatusResponse update(EventsObjectivesUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/objectives", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Event Objective.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=objectives#delete-v1-events-objectives">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/objectives", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
