// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsMiscExpensesCreditsAttachmentsListRequest;
import com.exhibitday.requests.EventsMiscExpensesCreditsAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events misc expenses credits attachments. */
public final class EventsMiscExpensesCreditsAttachmentsResource {
    private final Transport transport;

    EventsMiscExpensesCreditsAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Misc. Expense / Credit General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long miscExpenseCreditId) { return list(miscExpenseCreditId, new EventsMiscExpensesCreditsAttachmentsListRequest()); }

    /**
     * Retrieve Misc. Expense / Credit General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long miscExpenseCreditId, EventsMiscExpensesCreditsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("misc_expense_credit_id", miscExpenseCreditId);
        return transport.send(new Call("GET", "/v1/events/misc_expenses_credits/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Misc. Expense / Credit General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long miscExpenseCreditId) { return listAll(miscExpenseCreditId, new EventsMiscExpensesCreditsAttachmentsListRequest()); }

    /**
     * Retrieve Misc. Expense / Credit General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long miscExpenseCreditId, EventsMiscExpensesCreditsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("misc_expense_credit_id", miscExpenseCreditId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/events/misc_expenses_credits/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Misc. Expense / Credit General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsMiscExpensesCreditsAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Misc. Expense / Credit General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(EventsMiscExpensesCreditsAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("misc_expense_credit_id", "file");
        return transport.send(new Call("POST", "/v1/events/misc_expenses_credits/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove a Misc. Expense / Credit General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/misc_expenses_credits/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download a Misc. Expense / Credit General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/events/misc_expenses_credits/attachments/download", Call.Retry.SAFE).query(query));
    }
}
