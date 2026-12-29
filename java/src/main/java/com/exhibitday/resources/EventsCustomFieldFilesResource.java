// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.CustomFieldFileAttachment;
import com.exhibitday.models.Event;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsCustomFieldFilesListRequest;
import com.exhibitday.requests.EventsCustomFieldFilesUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events custom field files. */
public final class EventsCustomFieldFilesResource {
    private final Transport transport;

    EventsCustomFieldFilesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Custom File Attachments for an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public Page<CustomFieldFileAttachment> list(long eventId) { return list(eventId, new EventsCustomFieldFilesListRequest()); }

    /**
     * Retrieve Custom File Attachments for an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public Page<CustomFieldFileAttachment> list(long eventId, EventsCustomFieldFilesListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.send(new Call("GET", "/v1/events/custom_fields/file_attachment", Call.Retry.SAFE).query(query), Transport.page(CustomFieldFileAttachment.class));
    }

    /**
     * Retrieve Custom File Attachments for an Event. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public Iterable<CustomFieldFileAttachment> listAll(long eventId) { return listAll(eventId, new EventsCustomFieldFilesListRequest()); }

    /**
     * Retrieve Custom File Attachments for an Event. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public Iterable<CustomFieldFileAttachment> listAll(long eventId, EventsCustomFieldFilesListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return Transport.pages(values -> transport.<Page<CustomFieldFileAttachment>>send(new Call("GET", "/v1/events/custom_fields/file_attachment", Call.Retry.SAFE).query(values), Transport.page(CustomFieldFileAttachment.class)), query, 100);
    }

    /**
     * Add a Custom File Attachment to an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment upload(EventsCustomFieldFilesUploadRequest request) { return upload(request, null); }

    /**
     * Add a Custom File Attachment to an Event. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#post-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public CustomFieldFileAttachment upload(EventsCustomFieldFilesUploadRequest request, String idempotencyKey) {
        request.require("event_id", "field_name", "file");
        return transport.send(new Call("POST", "/v1/events/custom_fields/file_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(CustomFieldFileAttachment.class));
    }

    /**
     * Remove a Custom File Attachment From an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#delete-v1-events-custom_fields-file_attachment">API reference</a>
     */
    public StatusResponse delete(long eventId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        query.put("field_name", fieldName);
        return transport.send(new Call("DELETE", "/v1/events/custom_fields/file_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Custom File Attachment of an Event.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1#get-v1-events-custom_fields-file_attachment-download">API reference</a>
     */
    public DownloadedFile download(long eventId, String fieldName) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("event_id", eventId);
        query.put("field_name", fieldName);
        return transport.download(new Call("GET", "/v1/events/custom_fields/file_attachment/download", Call.Retry.SAFE).query(query));
    }
}
