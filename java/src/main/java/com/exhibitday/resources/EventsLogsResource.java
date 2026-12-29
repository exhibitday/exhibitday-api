// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.EventsLogsListRequest;
import java.util.Map;

/** Calls for events logs. */
public final class EventsLogsResource {
    private final Transport transport;

    EventsLogsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve an Event's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=logs#get-v1-events-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long eventId) { return list(eventId, new EventsLogsListRequest()); }

    /**
     * Retrieve an Event's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=logs#get-v1-events-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long eventId, EventsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.send(new Call("GET", "/v1/events/logs", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve an Event's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=logs#get-v1-events-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long eventId) { return listAll(eventId, new EventsLogsListRequest()); }

    /**
     * Retrieve an Event's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=logs#get-v1-events-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long eventId, EventsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/events/logs", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
