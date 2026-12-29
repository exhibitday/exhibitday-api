// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.EventCollectionAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsAttachmentsListRequest;
import com.exhibitday.requests.EventsAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events attachments. */
public final class EventsAttachmentsResource {
    private final Transport transport;

    EventsAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve General File Attachments for an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments">API reference</a>
     */
    public Page<EventCollectionAttachment> list(long eventId) { return list(eventId, new EventsAttachmentsListRequest()); }

    /**
     * Retrieve General File Attachments for an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments">API reference</a>
     */
    public Page<EventCollectionAttachment> list(long eventId, EventsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.send(new Call("GET", "/v1/events/attachments", Call.Retry.SAFE).query(query), Transport.page(EventCollectionAttachment.class));
    }

    /**
     * Retrieve General File Attachments for an Event. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments">API reference</a>
     */
    public Iterable<EventCollectionAttachment> listAll(long eventId) { return listAll(eventId, new EventsAttachmentsListRequest()); }

    /**
     * Retrieve General File Attachments for an Event. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments">API reference</a>
     */
    public Iterable<EventCollectionAttachment> listAll(long eventId, EventsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return Transport.pages(values -> transport.<Page<EventCollectionAttachment>>send(new Call("GET", "/v1/events/attachments", Call.Retry.SAFE).query(values), Transport.page(EventCollectionAttachment.class)), query, 100);
    }

    /**
     * Add a General File Attachment to an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-attachments">API reference</a>
     */
    public Page<EventCollectionAttachment> upload(EventsAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add a General File Attachment to an Event. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-attachments">API reference</a>
     */
    public Page<EventCollectionAttachment> upload(EventsAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("event_id", "file", "description");
        return transport.send(new Call("POST", "/v1/events/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(EventCollectionAttachment.class));
    }

    /**
     * Remove a General File Attachment From an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Event's General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/attachments/download", Call.Retry.SAFE).query(query));
    }
}
