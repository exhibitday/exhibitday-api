// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.miscAnnualExpenses.list. */
public final class FinancialsMiscAnnualExpensesListRequest extends RequestValues {
    /** Only list the expenses of this budget year, for example 2030. Omit it for every year. GET /v1/references/budget_years lists the years you can choose, with or without a saved budget. */
    public FinancialsMiscAnnualExpensesListRequest filterByBudgetYear(BigDecimal value) { put("filter_by_budget_year", value); return this; }

    /** The most expenses to return, as a whole number of 1 or more. Omit it for all remaining expenses. */
    public FinancialsMiscAnnualExpensesListRequest limit(Long value) { put("$limit", value); return this; }

    public FinancialsMiscAnnualExpensesListRequest limit(long value) { put("$limit", value); return this; }

    /** How many expenses to skip before the first one returned (0 by default). */
    public FinancialsMiscAnnualExpensesListRequest offset(Long value) { put("$offset", value); return this; }

    public FinancialsMiscAnnualExpensesListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsMiscAnnualExpensesListRequest clear(String name) { put(name, null); return this; }
}
