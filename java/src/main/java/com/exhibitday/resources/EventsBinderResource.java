// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.requests.EventsBinderExportRequest;
import java.util.Map;

/** Calls for events binder. */
public final class EventsBinderResource {
    private final Transport transport;

    EventsBinderResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Export an Event Binder.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-binder-export">API reference</a>
     */
    public DownloadedFile export(long eventId) { return export(eventId, new EventsBinderExportRequest()); }

    /**
     * Export an Event Binder.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-binder-export">API reference</a>
     */
    public DownloadedFile export(long eventId, EventsBinderExportRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.download(new Call("GET", "/v1/events/binder/export", Call.Retry.SAFE).query(query));
    }
}
