// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.miscAnnualExpenses.update. */
public final class FinancialsMiscAnnualExpensesUpdateRequest extends RequestValues {
    /** Required. The id of the annual miscellaneous expense you would like to retrieve or change. Use the id returned for this expense. */
    public FinancialsMiscAnnualExpensesUpdateRequest id(Long value) { put("id", value); return this; }

    public FinancialsMiscAnnualExpensesUpdateRequest id(long value) { put("id", value); return this; }

    /** Optionally confirm the budget year for this expense. If supplied, it must match the current year; an existing expense cannot be moved to another budget year. */
    public FinancialsMiscAnnualExpensesUpdateRequest budgetYear(BigDecimal value) { put("budget_year", value); return this; }

    /** The description shown under Annual Budgets, up to 500 characters. Omit it or send a blank value to keep the current description. Send `null` to use Misc. Expense. */
    public FinancialsMiscAnnualExpensesUpdateRequest description(String value) { put("description", value); return this; }

    /** The amount you plan to spend on this annual expense. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesUpdateRequest plannedAmount(BigDecimal value) { put("planned_amount", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public FinancialsMiscAnnualExpensesUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public FinancialsMiscAnnualExpensesUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsMiscAnnualExpensesUpdateRequest clear(String name) { put(name, null); return this; }
}
