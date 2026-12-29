// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsStaffAttachmentsListRequest;
import com.exhibitday.requests.EventsStaffAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events staff attachments. */
public final class EventsStaffAttachmentsResource {
    private final Transport transport;

    EventsStaffAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Attendee / Registration General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long staffEntryId) { return list(staffEntryId, new EventsStaffAttachmentsListRequest()); }

    /**
     * Retrieve Attendee / Registration General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long staffEntryId, EventsStaffAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("staff_entry_id", staffEntryId);
        return transport.send(new Call("GET", "/v1/events/staff/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Attendee / Registration General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long staffEntryId) { return listAll(staffEntryId, new EventsStaffAttachmentsListRequest()); }

    /**
     * Retrieve Attendee / Registration General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long staffEntryId, EventsStaffAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("staff_entry_id", staffEntryId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/staff/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Attendee / Registration General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsStaffAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Attendee / Registration General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#post-v1-events-staff-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsStaffAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("staff_entry_id", "file");
        return transport.send(new Call("POST", "/v1/events/staff/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove an Attendee / Registration General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#delete-v1-events-staff-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/staff/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Attendee / Registration General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=staff#get-v1-events-staff-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/staff/attachments/download", Call.Retry.SAFE).query(query));
    }
}
