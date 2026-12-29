// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.EventDateGroup;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsDatesListRequest;
import com.exhibitday.requests.EventsDatesUpdateRequest;
import java.util.Map;

/** Calls for events dates. */
public final class EventsDatesResource {
    private final Transport transport;

    EventsDatesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Event Dates and Hours.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates">API reference</a>
     */
    public Page<EventDateGroup> list(long eventId) { return list(eventId, new EventsDatesListRequest()); }

    /**
     * Retrieve Event Dates and Hours.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates">API reference</a>
     */
    public Page<EventDateGroup> list(long eventId, EventsDatesListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.send(new Call("GET", "/v1/events/dates", Call.Retry.SAFE).query(query), Transport.page(EventDateGroup.class));
    }

    /**
     * Retrieve Event Dates and Hours. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates">API reference</a>
     */
    public Iterable<EventDateGroup> listAll(long eventId) { return listAll(eventId, new EventsDatesListRequest()); }

    /**
     * Retrieve Event Dates and Hours. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-dates">API reference</a>
     */
    public Iterable<EventDateGroup> listAll(long eventId, EventsDatesListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return Transport.pages(values -> transport.<Page<EventDateGroup>>send(new Call("GET", "/v1/events/dates", Call.Retry.SAFE).query(values), Transport.page(EventDateGroup.class)), query, 100);
    }

    /**
     * Update Event Dates and Hours.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-dates">API reference</a>
     */
    public StatusResponse update(EventsDatesUpdateRequest request) {
        request.require("event_id", "date_type_id");
        return transport.send(new Call("PATCH", "/v1/events/dates", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }
}
