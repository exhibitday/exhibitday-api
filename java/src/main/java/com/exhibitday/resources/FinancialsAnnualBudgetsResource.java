// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.AnnualBudget;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.FinancialsAnnualBudgetsListRequest;
import com.exhibitday.requests.FinancialsAnnualBudgetsUpdateRequest;
import java.util.Map;

/** Calls for financials annual budgets. */
public final class FinancialsAnnualBudgetsResource {
    private final Transport transport;

    FinancialsAnnualBudgetsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Annual Budgets.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets">API reference</a>
     */
    public Page<AnnualBudget> list() { return list(new FinancialsAnnualBudgetsListRequest()); }

    /**
     * Retrieve Annual Budgets.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets">API reference</a>
     */
    public Page<AnnualBudget> list(FinancialsAnnualBudgetsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/financials/annual_budgets", Call.Retry.SAFE).query(query), Transport.page(AnnualBudget.class));
    }

    /**
     * Retrieve Annual Budgets. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets">API reference</a>
     */
    public Iterable<AnnualBudget> listAll() { return listAll(new FinancialsAnnualBudgetsListRequest()); }

    /**
     * Retrieve Annual Budgets. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-annual_budgets">API reference</a>
     */
    public Iterable<AnnualBudget> listAll(FinancialsAnnualBudgetsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<AnnualBudget>>send(new Call("GET", "/v1/financials/annual_budgets", Call.Retry.SAFE).query(values), Transport.page(AnnualBudget.class)), query, 100);
    }

    /**
     * Update an Annual Budget.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#patch-v1-financials-annual_budgets">API reference</a>
     */
    public StatusResponse update(FinancialsAnnualBudgetsUpdateRequest request) {
        request.require("budget_year");
        return transport.send(new Call("PATCH", "/v1/financials/annual_budgets", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }
}
