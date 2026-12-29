// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Cost;
import com.exhibitday.models.CostCenterReportRow;
import com.exhibitday.requests.FinancialsCostCenterBreakdownListRequest;
import java.math.BigDecimal;
import java.util.Map;

/** Calls for financials cost center breakdown. */
public final class FinancialsCostCenterBreakdownResource {
    private final Transport transport;

    FinancialsCostCenterBreakdownResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Costs by Cost Center.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown">API reference</a>
     */
    public Page<CostCenterReportRow> list(BigDecimal filterByBudgetYear) { return list(filterByBudgetYear, new FinancialsCostCenterBreakdownListRequest()); }

    /**
     * Retrieve Costs by Cost Center.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown">API reference</a>
     */
    public Page<CostCenterReportRow> list(BigDecimal filterByBudgetYear, FinancialsCostCenterBreakdownListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("filter_by_budget_year", filterByBudgetYear);
        return transport.send(new Call("GET", "/v1/financials/cost_center_breakdown", Call.Retry.SAFE).query(query), Transport.page(CostCenterReportRow.class));
    }

    /**
     * Retrieve Costs by Cost Center. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown">API reference</a>
     */
    public Iterable<CostCenterReportRow> listAll(BigDecimal filterByBudgetYear) { return listAll(filterByBudgetYear, new FinancialsCostCenterBreakdownListRequest()); }

    /**
     * Retrieve Costs by Cost Center. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-cost_center_breakdown">API reference</a>
     */
    public Iterable<CostCenterReportRow> listAll(BigDecimal filterByBudgetYear, FinancialsCostCenterBreakdownListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("filter_by_budget_year", filterByBudgetYear);
        return Transport.pages(values -> transport.<Page<CostCenterReportRow>>send(new Call("GET", "/v1/financials/cost_center_breakdown", Call.Retry.SAFE).query(values), Transport.page(CostCenterReportRow.class)), query, 100);
    }
}
