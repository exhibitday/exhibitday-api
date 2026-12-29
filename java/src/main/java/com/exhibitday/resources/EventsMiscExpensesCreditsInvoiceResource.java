// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedInvoiceAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsMiscExpensesCreditsInvoiceReplaceRequest;
import com.exhibitday.requests.EventsMiscExpensesCreditsInvoiceUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events misc expenses credits invoice. */
public final class EventsMiscExpensesCreditsInvoiceResource {
    private final Transport transport;

    EventsMiscExpensesCreditsInvoiceResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Download Misc. Expense / Credit Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-invoice_attachment-download">API reference</a>
     */
    public DownloadedFile download(long miscExpenseCreditId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("misc_expense_credit_id", miscExpenseCreditId);
        return transport.download(new Call("GET", "/v1/events/misc_expenses_credits/invoice_attachment/download", Call.Retry.SAFE).query(query));
    }

    /**
     * Add Misc. Expense / Credit Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsMiscExpensesCreditsInvoiceUploadRequest request) { return upload(request, null); }

    /**
     * Add Misc. Expense / Credit Invoice Attachment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment upload(EventsMiscExpensesCreditsInvoiceUploadRequest request, String idempotencyKey) {
        request.require("misc_expense_credit_id", "file");
        return transport.send(new Call("POST", "/v1/events/misc_expenses_credits/invoice_attachment", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Replace Misc. Expense / Credit Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits-invoice_attachment">API reference</a>
     */
    public ScopedInvoiceAttachment replace(EventsMiscExpensesCreditsInvoiceReplaceRequest request) {
        request.require("misc_expense_credit_id", "file");
        return transport.send(new Call("PATCH", "/v1/events/misc_expenses_credits/invoice_attachment", Call.Retry.SAFE).form(request.asMap()), Transport.type(ScopedInvoiceAttachment.class));
    }

    /**
     * Remove Misc. Expense / Credit Invoice Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-invoice_attachment">API reference</a>
     */
    public StatusResponse delete(long miscExpenseCreditId) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("misc_expense_credit_id", miscExpenseCreditId);
        return transport.send(new Call("DELETE", "/v1/events/misc_expenses_credits/invoice_attachment", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
