// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.Sponsorship;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsSponsorshipsInvoiceReplaceRequest;
import com.exhibitday.requests.EventsSponsorshipsInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events sponsorships invoice. */
public final class EventsSponsorshipsInvoiceResource {
    private final Transport transport;

    EventsSponsorshipsInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Sponsorship Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#get-v1-events-sponsorships-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long sponsorshipId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("sponsorship_id", sponsorshipId);
        return transport.download(new Call("GET", "/v1/events/sponsorships/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Sponsorship Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsSponsorshipsInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Sponsorship Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#post-v1-events-sponsorships-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsSponsorshipsInvoiceUploadRequest request, String idempotencyKey) {
        request.require("sponsorship_id", "file");
        return transport.send(new Call("POST", "/v1/events/sponsorships/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Sponsorship Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#patch-v1-events-sponsorships-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsSponsorshipsInvoiceReplaceRequest request) {
        request.require("sponsorship_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/sponsorships/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Sponsorship Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=sponsorships#delete-v1-events-sponsorships-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long sponsorshipId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("sponsorship_id", sponsorshipId);
        return transport.send(new Call("DELETE", "/v1/events/sponsorships/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
