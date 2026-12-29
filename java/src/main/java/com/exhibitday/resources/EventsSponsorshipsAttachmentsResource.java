// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.Sponsorship;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsSponsorshipsAttachmentsListRequest;
import com.exhibitday.requests.EventsSponsorshipsAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events sponsorships attachments. */
public final class EventsSponsorshipsAttachmentsResource {
    private final Transport transport;

    EventsSponsorshipsAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Sponsorship General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long sponsorshipId) { return list(sponsorshipId, new EventsSponsorshipsAttachmentsListRequest()); }

    /**
     * Retrieve Sponsorship General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long sponsorshipId, EventsSponsorshipsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("sponsorship_id", sponsorshipId);
        return transport.send(new Call("GET", "/v1/events/sponsorships/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Sponsorship General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long sponsorshipId) { return listAll(sponsorshipId, new EventsSponsorshipsAttachmentsListRequest()); }

    /**
     * Retrieve Sponsorship General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long sponsorshipId, EventsSponsorshipsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("sponsorship_id", sponsorshipId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/sponsorships/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Sponsorship General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsSponsorshipsAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Sponsorship General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsSponsorshipsAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("sponsorship_id", "file");
        return transport.send(new Call("POST", "/v1/events/sponsorships/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove a Sponsorship General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#delete-v1-events-sponsorships-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/sponsorships/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Sponsorship General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/sponsorships/attachments/download", Call.Retry.SAFE).query(query));
    }
}
