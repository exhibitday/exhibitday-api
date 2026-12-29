// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for financials budgets. */
public final class FinancialsBudgetsResource {
    private final Transport transport;

    FinancialsBudgetsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Export Annual Budget Allocation Breakdown.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=4#get-v1-financials-budgets-export">API reference</a>
     */
    public DownloadedFile export(BigDecimal budgetYear) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("budget_year", budgetYear);
        return transport.download(new Call("GET", "/v1/financials/budgets/export", Call.Retry.SAFE).query(query));
    }
}
