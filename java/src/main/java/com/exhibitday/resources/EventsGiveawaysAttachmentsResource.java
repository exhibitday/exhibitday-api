// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Giveaway;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsGiveawaysAttachmentsListRequest;
import com.exhibitday.requests.EventsGiveawaysAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events giveaways attachments. */
public final class EventsGiveawaysAttachmentsResource {
    private final Transport transport;

    EventsGiveawaysAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Giveaway General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long giveawayId) { return list(giveawayId, new EventsGiveawaysAttachmentsListRequest()); }

    /**
     * Retrieve Giveaway General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long giveawayId, EventsGiveawaysAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("giveaway_id", giveawayId);
        return transport.send(new Call("GET", "/v1/events/giveaways/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Giveaway General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long giveawayId) { return listAll(giveawayId, new EventsGiveawaysAttachmentsListRequest()); }

    /**
     * Retrieve Giveaway General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long giveawayId, EventsGiveawaysAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("giveaway_id", giveawayId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/giveaways/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Giveaway General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsGiveawaysAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Giveaway General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsGiveawaysAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("giveaway_id", "file");
        return transport.send(new Call("POST", "/v1/events/giveaways/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove a Giveaway General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#delete-v1-events-giveaways-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/giveaways/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Giveaway General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/giveaways/attachments/download", Call.Retry.SAFE).query(query));
    }
}
