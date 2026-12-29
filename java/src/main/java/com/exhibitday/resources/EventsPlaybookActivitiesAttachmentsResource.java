// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsPlaybookActivitiesAttachmentsListRequest;
import com.exhibitday.requests.EventsPlaybookActivitiesAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events playbook activities attachments. */
public final class EventsPlaybookActivitiesAttachmentsResource {
    private final Transport transport;

    EventsPlaybookActivitiesAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Playbook Activity General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long playbookActivityId) { return list(playbookActivityId, new EventsPlaybookActivitiesAttachmentsListRequest()); }

    /**
     * Retrieve Playbook Activity General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long playbookActivityId, EventsPlaybookActivitiesAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("playbook_activity_id", playbookActivityId);
        return transport.send(new Call("GET", "/v1/events/playbook_activities/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Playbook Activity General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long playbookActivityId) { return listAll(playbookActivityId, new EventsPlaybookActivitiesAttachmentsListRequest()); }

    /**
     * Retrieve Playbook Activity General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long playbookActivityId, EventsPlaybookActivitiesAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("playbook_activity_id", playbookActivityId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/playbook_activities/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Playbook Activity General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsPlaybookActivitiesAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Playbook Activity General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activities-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsPlaybookActivitiesAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("playbook_activity_id", "file");
        return transport.send(new Call("POST", "/v1/events/playbook_activities/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove a Playbook Activity General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#delete-v1-events-playbook_activities-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/playbook_activities/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Playbook Activity General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activities-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/playbook_activities/attachments/download", Call.Retry.SAFE).query(query));
    }
}
