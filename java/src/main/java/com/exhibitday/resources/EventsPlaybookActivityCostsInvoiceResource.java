// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Cost;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsPlaybookActivityCostsInvoiceReplaceRequest;
import com.exhibitday.requests.EventsPlaybookActivityCostsInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events playbook activity costs invoice. */
public final class EventsPlaybookActivityCostsInvoiceResource {
    private final Transport transport;

    EventsPlaybookActivityCostsInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Playbook Cost Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#get-v1-events-playbook_activity_costs-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long playbookActivityCostId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("playbook_activity_cost_id", playbookActivityCostId);
        return transport.download(new Call("GET", "/v1/events/playbook_activity_costs/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Playbook Cost Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activity_costs-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsPlaybookActivityCostsInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Playbook Cost Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#post-v1-events-playbook_activity_costs-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsPlaybookActivityCostsInvoiceUploadRequest request, String idempotencyKey) {
        request.require("playbook_activity_cost_id", "file");
        return transport.send(new Call("POST", "/v1/events/playbook_activity_costs/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Playbook Cost Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#patch-v1-events-playbook_activity_costs-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsPlaybookActivityCostsInvoiceReplaceRequest request) {
        request.require("playbook_activity_cost_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/playbook_activity_costs/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Playbook Cost Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=1&amp;topic=playbook#delete-v1-events-playbook_activity_costs-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long playbookActivityCostId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("playbook_activity_cost_id", playbookActivityCostId);
        return transport.send(new Call("DELETE", "/v1/events/playbook_activity_costs/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
