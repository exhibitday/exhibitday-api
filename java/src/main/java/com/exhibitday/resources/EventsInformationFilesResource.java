// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.InformationDocument;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsInformationFilesReplaceRequest;
import com.exhibitday.requests.EventsInformationFilesUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events information files. */
public final class EventsInformationFilesResource {
    private final Transport transport;

    EventsInformationFilesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment">API reference</a>
     */
    public InformationDocument get(long eventId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        query.put("field_name", fieldName);
        return transport.send(new Call("GET", "/v1/events/information/file_attachment", Call.Retry.SAFE).query(query), Transport.type(InformationDocument.class));
    }

    /**
     * Add an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-information-file_attachment">API reference</a>
     */
    public InformationDocument upload(EventsInformationFilesUploadRequest request) { return upload(request, null); }

    /**
     * Add an Event Prospectus/Floor Plan/Exhibit Rules File Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-information-file_attachment">API reference</a>
     */
    public InformationDocument upload(EventsInformationFilesUploadRequest request, String idempotencyKey) {
        request.require("event_id", "field_name");
        return transport.send(new Call("POST", "/v1/events/information/file_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(InformationDocument.class));
    }

    /**
     * Replace an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#patch-v1-events-information-file_attachment">API reference</a>
     */
    public InformationDocument replace(EventsInformationFilesReplaceRequest request) {
        request.require("event_id", "field_name");
        return transport.send(new Call("PATCH", "/v1/events/information/file_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(InformationDocument.class));
    }

    /**
     * Remove an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-information-file_attachment">API reference</a>
     */
    public StatusResponse delete(long eventId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        query.put("field_name", fieldName);
        return transport.send(new Call("DELETE", "/v1/events/information/file_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Event Prospectus/Floor Plan/Exhibit Rules File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-information-file_attachment-download">API reference</a>
     */
    public DownloadedFile download(long eventId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        query.put("field_name", fieldName);
        return transport.download(new Call("GET", "/v1/events/information/file_attachment/download", Call.Retry.SAFE).query(query));
    }
}
