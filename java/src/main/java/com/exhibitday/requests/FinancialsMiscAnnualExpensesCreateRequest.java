// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.miscAnnualExpenses.create. */
public final class FinancialsMiscAnnualExpensesCreateRequest extends RequestValues {
    /** Required. The budget year to add the expense to, such as 2026. Choose a year from GET /v1/references/budget_years. If that year does not have an annual budget yet, ExhibitDay creates it with zero planned budgets, the same way the Annual Budgets page does. */
    public FinancialsMiscAnnualExpensesCreateRequest budgetYear(BigDecimal value) { put("budget_year", value); return this; }

    /** The description shown under Annual Budgets, up to 500 characters. Omit it or leave it blank to use Misc. Expense. */
    public FinancialsMiscAnnualExpensesCreateRequest description(String value) { put("description", value); return this; }

    /** The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesCreateRequest plannedAmount(BigDecimal value) { put("planned_amount", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsMiscAnnualExpensesCreateRequest clear(String name) { put(name, null); return this; }
}
