// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.EventMiscExpenseCredit;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.EventsMiscExpensesCreditsCreateRequest;
import com.exhibitday.requests.EventsMiscExpensesCreditsGetRequest;
import com.exhibitday.requests.EventsMiscExpensesCreditsListRequest;
import com.exhibitday.requests.EventsMiscExpensesCreditsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for events misc expenses credits. */
public final class EventsMiscExpensesCreditsResource {
    private final Transport transport;
    private final EventsMiscExpensesCreditsInvoiceResource invoice;
    private final EventsMiscExpensesCreditsAttachmentsResource attachments;

    EventsMiscExpensesCreditsResource(Transport transport) {
        this.transport = transport;
        this.invoice = new EventsMiscExpensesCreditsInvoiceResource(transport);
        this.attachments = new EventsMiscExpensesCreditsAttachmentsResource(transport);
    }

    public EventsMiscExpensesCreditsInvoiceResource invoice() { return invoice; }

    public EventsMiscExpensesCreditsAttachmentsResource attachments() { return attachments; }

    /**
     * Retrieve a Single Misc. Expense / Credit by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-info">API reference</a>
     */
    public EventMiscExpenseCredit get(long id) { return get(id, new EventsMiscExpensesCreditsGetRequest()); }

    /**
     * Retrieve a Single Misc. Expense / Credit by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits-info">API reference</a>
     */
    public EventMiscExpenseCredit get(long id, EventsMiscExpensesCreditsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/events/misc_expenses_credits/info", Call.Retry.SAFE).query(query), Transport.type(EventMiscExpenseCredit.class));
    }

    /**
     * Retrieve Misc. Expenses &amp; Credits.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits">API reference</a>
     */
    public Page<EventMiscExpenseCredit> list() { return list(new EventsMiscExpensesCreditsListRequest()); }

    /**
     * Retrieve Misc. Expenses &amp; Credits.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits">API reference</a>
     */
    public Page<EventMiscExpenseCredit> list(EventsMiscExpensesCreditsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/events/misc_expenses_credits", Call.Retry.SAFE).query(query), Transport.page(EventMiscExpenseCredit.class));
    }

    /**
     * Retrieve Misc. Expenses &amp; Credits. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits">API reference</a>
     */
    public Iterable<EventMiscExpenseCredit> listAll() { return listAll(new EventsMiscExpensesCreditsListRequest()); }

    /**
     * Retrieve Misc. Expenses &amp; Credits. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#get-v1-events-misc_expenses_credits">API reference</a>
     */
    public Iterable<EventMiscExpenseCredit> listAll(EventsMiscExpensesCreditsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<EventMiscExpenseCredit>>send(new Call("GET", "/v1/events/misc_expenses_credits", Call.Retry.SAFE).query(values), Transport.page(EventMiscExpenseCredit.class)), query, 100);
    }

    /**
     * Add a Misc. Expense / Credit.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits">API reference</a>
     */
    public EventMiscExpenseCredit create(EventsMiscExpensesCreditsCreateRequest request) { return create(request, null); }

    /**
     * Add a Misc. Expense / Credit. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#post-v1-events-misc_expenses_credits">API reference</a>
     */
    public EventMiscExpenseCredit create(EventsMiscExpensesCreditsCreateRequest request, String idempotencyKey) {
        request.require("event_id", "description");
        return transport.send(new Call("POST", "/v1/events/misc_expenses_credits", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(EventMiscExpenseCredit.class));
    }

    /**
     * Update a Misc. Expense / Credit.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#patch-v1-events-misc_expenses_credits">API reference</a>
     */
    public StatusResponse update(EventsMiscExpensesCreditsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/events/misc_expenses_credits", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Misc. Expense / Credit.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=100#delete-v1-events-misc_expenses_credits">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/events/misc_expenses_credits", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
