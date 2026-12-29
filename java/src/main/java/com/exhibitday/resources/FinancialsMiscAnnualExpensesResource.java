// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.AnnualExpense;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.FinancialsMiscAnnualExpensesCreateRequest;
import com.exhibitday.requests.FinancialsMiscAnnualExpensesGetRequest;
import com.exhibitday.requests.FinancialsMiscAnnualExpensesListRequest;
import com.exhibitday.requests.FinancialsMiscAnnualExpensesUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for financials misc annual expenses. */
public final class FinancialsMiscAnnualExpensesResource {
    private final Transport transport;

    FinancialsMiscAnnualExpensesResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Annual Miscellaneous Expense by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses-info">API reference</a>
     */
    public AnnualExpense get(long id) { return get(id, new FinancialsMiscAnnualExpensesGetRequest()); }

    /**
     * Retrieve a Single Annual Miscellaneous Expense by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses-info">API reference</a>
     */
    public AnnualExpense get(long id, FinancialsMiscAnnualExpensesGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/financials/misc_annual_expenses/info", Call.Retry.SAFE).query(query), Transport.type(AnnualExpense.class));
    }

    /**
     * List Annual Miscellaneous Expenses.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses">API reference</a>
     */
    public Page<AnnualExpense> list() { return list(new FinancialsMiscAnnualExpensesListRequest()); }

    /**
     * List Annual Miscellaneous Expenses.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses">API reference</a>
     */
    public Page<AnnualExpense> list(FinancialsMiscAnnualExpensesListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/financials/misc_annual_expenses", Call.Retry.SAFE).query(query), Transport.page(AnnualExpense.class));
    }

    /**
     * List Annual Miscellaneous Expenses. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses">API reference</a>
     */
    public Iterable<AnnualExpense> listAll() { return listAll(new FinancialsMiscAnnualExpensesListRequest()); }

    /**
     * List Annual Miscellaneous Expenses. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expenses">API reference</a>
     */
    public Iterable<AnnualExpense> listAll(FinancialsMiscAnnualExpensesListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<AnnualExpense>>send(new Call("GET", "/v1/financials/misc_annual_expenses", Call.Retry.SAFE).query(values), Transport.page(AnnualExpense.class)), query, 100);
    }

    /**
     * Create an Annual Miscellaneous Expense.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#post-v1-financials-misc_annual_expenses">API reference</a>
     */
    public AnnualExpense create(FinancialsMiscAnnualExpensesCreateRequest request) { return create(request, null); }

    /**
     * Create an Annual Miscellaneous Expense. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#post-v1-financials-misc_annual_expenses">API reference</a>
     */
    public AnnualExpense create(FinancialsMiscAnnualExpensesCreateRequest request, String idempotencyKey) {
        request.require("budget_year");
        return transport.send(new Call("POST", "/v1/financials/misc_annual_expenses", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(AnnualExpense.class));
    }

    /**
     * Update an Annual Miscellaneous Expense.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#patch-v1-financials-misc_annual_expenses">API reference</a>
     */
    public StatusResponse update(FinancialsMiscAnnualExpensesUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/financials/misc_annual_expenses", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Annual Miscellaneous Expense.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#delete-v1-financials-misc_annual_expenses">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/financials/misc_annual_expenses", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
