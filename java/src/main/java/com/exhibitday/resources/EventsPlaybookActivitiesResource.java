// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.PlaybookActivity;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsPlaybookActivitiesCreateRequest;
import com.exhibitday.requests.EventsPlaybookActivitiesGetRequest;
import com.exhibitday.requests.EventsPlaybookActivitiesListRequest;
import com.exhibitday.requests.EventsPlaybookActivitiesUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events playbook activities. */
public final class EventsPlaybookActivitiesResource {
    private final Transport transport;
    private final EventsPlaybookActivitiesAttachmentsResource attachments;

    EventsPlaybookActivitiesResource(Transport transport) {
        this.transport = transport;
        this.attachments = new EventsPlaybookActivitiesAttachmentsResource(transport);
    }

    public EventsPlaybookActivitiesAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Playbook Activity by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-info">API reference</a>
     */
    public PlaybookActivity get(long id) { return get(id, new EventsPlaybookActivitiesGetRequest()); }

    /**
     * Retrieve a Single Playbook Activity by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-info">API reference</a>
     */
    public PlaybookActivity get(long id, EventsPlaybookActivitiesGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/playbook_activities/info", Call.Retry.SAFE).query(query), Transport.type(PlaybookActivity.class));
    }

    /**
     * Retrieve Playbook Activities.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities">API reference</a>
     */
    public Page<PlaybookActivity> list() { return list(new EventsPlaybookActivitiesListRequest()); }

    /**
     * Retrieve Playbook Activities.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities">API reference</a>
     */
    public Page<PlaybookActivity> list(EventsPlaybookActivitiesListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/playbook_activities", Call.Retry.SAFE).query(query), Transport.page(PlaybookActivity.class));
    }

    /**
     * Retrieve Playbook Activities. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities">API reference</a>
     */
    public Iterable<PlaybookActivity> listAll() { return listAll(new EventsPlaybookActivitiesListRequest()); }

    /**
     * Retrieve Playbook Activities. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities">API reference</a>
     */
    public Iterable<PlaybookActivity> listAll(EventsPlaybookActivitiesListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<PlaybookActivity>>send(new Call("GET", "/v1/events/playbook_activities", Call.Retry.SAFE).query(values), Transport.page(PlaybookActivity.class)), query, 100);
    }

    /**
     * Add a Playbook Activity.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activities">API reference</a>
     */
    public PlaybookActivity create(EventsPlaybookActivitiesCreateRequest request) { return create(request, null); }

    /**
     * Add a Playbook Activity. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activities">API reference</a>
     */
    public PlaybookActivity create(EventsPlaybookActivitiesCreateRequest request, String idempotencyKey) {
        request.require("event_id", "title", "day_type_id", "day_number");
        return transport.send(new Call("POST", "/v1/events/playbook_activities", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(PlaybookActivity.class));
    }

    /**
     * Update a Playbook Activity.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#patch-v1-events-playbook_activities">API reference</a>
     */
    public StatusResponse update(EventsPlaybookActivitiesUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/playbook_activities", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Playbook Activity.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#delete-v1-events-playbook_activities">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/playbook_activities", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
