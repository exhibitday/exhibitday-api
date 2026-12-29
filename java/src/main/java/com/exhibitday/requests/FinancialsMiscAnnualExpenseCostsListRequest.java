// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.miscAnnualExpenseCosts.list. */
public final class FinancialsMiscAnnualExpenseCostsListRequest extends RequestValues {
    /** Only return the miscellaneous annual expense costs of this budget year, for example 2030. Omit it (or send all) for every year. budget_year is an older name for this parameter and is still accepted; send one of them. */
    public FinancialsMiscAnnualExpenseCostsListRequest filterByBudgetYear(BigDecimal value) { put("filter_by_budget_year", value); return this; }

    /** The most cost records to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching cost record and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
    public FinancialsMiscAnnualExpenseCostsListRequest limit(Long value) { put("$limit", value); return this; }

    public FinancialsMiscAnnualExpenseCostsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many cost records to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of cost records you received to $offset. */
    public FinancialsMiscAnnualExpenseCostsListRequest offset(Long value) { put("$offset", value); return this; }

    public FinancialsMiscAnnualExpenseCostsListRequest offset(long value) { put("$offset", value); return this; }

    /** Older name for filter_by_budget_year, still accepted. The specific budget year that you would like to retrieve miscellaneous annual expense costs for (e.g., 2026). */
    public FinancialsMiscAnnualExpenseCostsListRequest budgetYear(BigDecimal value) { put("budget_year", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsMiscAnnualExpenseCostsListRequest clear(String name) { put(name, null); return this; }
}
