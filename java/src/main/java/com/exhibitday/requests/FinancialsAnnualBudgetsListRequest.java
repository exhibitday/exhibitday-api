// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.annualBudgets.list. */
public final class FinancialsAnnualBudgetsListRequest extends RequestValues {
    /** Return only the saved budget for this year. Omit to list all saved budget years. A year that hasn't been set up returns an empty list. */
    public FinancialsAnnualBudgetsListRequest filterByBudgetYear(BigDecimal value) { put("filter_by_budget_year", value); return this; }

    /** The maximum number of rows to return. Omit to return all remaining matching rows. */
    public FinancialsAnnualBudgetsListRequest limit(Long value) { put("$limit", value); return this; }

    public FinancialsAnnualBudgetsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching rows to skip. */
    public FinancialsAnnualBudgetsListRequest offset(Long value) { put("$offset", value); return this; }

    public FinancialsAnnualBudgetsListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to `true` to include each year's `record_revision`. Send that value as `expected_revision` when you update the same year to check for conflicting changes. Changes to formatting saved in ExhibitDay can change the revision even when the Notes look the same. */
    public FinancialsAnnualBudgetsListRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsAnnualBudgetsListRequest clear(String name) { put(name, null); return this; }
}
