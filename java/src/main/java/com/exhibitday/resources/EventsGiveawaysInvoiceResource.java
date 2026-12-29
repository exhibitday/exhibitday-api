// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Giveaway;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsGiveawaysInvoiceReplaceRequest;
import com.exhibitday.requests.EventsGiveawaysInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events giveaways invoice. */
public final class EventsGiveawaysInvoiceResource {
    private final Transport transport;

    EventsGiveawaysInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Giveaway Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#get-v1-events-giveaways-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long giveawayId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("giveaway_id", giveawayId);
        return transport.download(new Call("GET", "/v1/events/giveaways/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Giveaway Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsGiveawaysInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Giveaway Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#post-v1-events-giveaways-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsGiveawaysInvoiceUploadRequest request, String idempotencyKey) {
        request.require("giveaway_id", "file");
        return transport.send(new Call("POST", "/v1/events/giveaways/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Giveaway Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#patch-v1-events-giveaways-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsGiveawaysInvoiceReplaceRequest request) {
        request.require("giveaway_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/giveaways/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Giveaway Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=giveaways#delete-v1-events-giveaways-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long giveawayId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("giveaway_id", giveawayId);
        return transport.send(new Call("DELETE", "/v1/events/giveaways/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
