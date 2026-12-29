// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.MiscAnnualExpenseCost;
import com.exhibitday.requests.FinancialsMiscAnnualExpenseCostsListRequest;
import java.util.Map;

/** Calls for financials misc annual expense costs. */
public final class FinancialsMiscAnnualExpenseCostsResource {
    private final Transport transport;

    FinancialsMiscAnnualExpenseCostsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Miscellaneous Annual Expense Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs">API reference</a>
     */
    public Page<MiscAnnualExpenseCost> list() { return list(new FinancialsMiscAnnualExpenseCostsListRequest()); }

    /**
     * Retrieve Miscellaneous Annual Expense Costs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs">API reference</a>
     */
    public Page<MiscAnnualExpenseCost> list(FinancialsMiscAnnualExpenseCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/financials/misc_annual_expense_costs", Call.Retry.SAFE).query(query), Transport.page(MiscAnnualExpenseCost.class));
    }

    /**
     * Retrieve Miscellaneous Annual Expense Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs">API reference</a>
     */
    public Iterable<MiscAnnualExpenseCost> listAll() { return listAll(new FinancialsMiscAnnualExpenseCostsListRequest()); }

    /**
     * Retrieve Miscellaneous Annual Expense Costs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4&amp;topic=misc-annual-expenses-credits#get-v1-financials-misc_annual_expense_costs">API reference</a>
     */
    public Iterable<MiscAnnualExpenseCost> listAll(FinancialsMiscAnnualExpenseCostsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<MiscAnnualExpenseCost>>send(new Call("GET", "/v1/financials/misc_annual_expense_costs", Call.Retry.SAFE).query(values), Transport.page(MiscAnnualExpenseCost.class)), query, 100);
    }
}
