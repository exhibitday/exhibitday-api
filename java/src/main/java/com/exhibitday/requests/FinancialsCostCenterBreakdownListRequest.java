// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for financials.costCenterBreakdown.list. */
public final class FinancialsCostCenterBreakdownListRequest extends RequestValues {
    /** Omit for all cost centers, use `0` for costs marked Not Specified, or use a cost center ID from your workspace. */
    public FinancialsCostCenterBreakdownListRequest filterByCostCenterId(Long value) { put("filter_by_cost_center_id", value); return this; }

    public FinancialsCostCenterBreakdownListRequest filterByCostCenterId(long value) { put("filter_by_cost_center_id", value); return this; }

    /** The maximum number of rows to return. Omit to return all remaining matching rows. */
    public FinancialsCostCenterBreakdownListRequest limit(Long value) { put("$limit", value); return this; }

    public FinancialsCostCenterBreakdownListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching rows to skip. */
    public FinancialsCostCenterBreakdownListRequest offset(Long value) { put("$offset", value); return this; }

    public FinancialsCostCenterBreakdownListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsCostCenterBreakdownListRequest clear(String name) { put(name, null); return this; }
}
