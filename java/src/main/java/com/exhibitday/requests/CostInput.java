// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.util.List;

/** Part of a request. */
public final class CostInput extends RequestValues {
    /** A cost with no cost center split. */
    public static CostInput of(BigDecimal amount) { return new CostInput().amount(amount); }

    public CostInput amount(BigDecimal value) { put("amount", value); return this; }

    public CostInput costCenterBreakdown(List<CostInputCostCenterBreakdownItem> value) { put("cost_center_breakdown", value); return this; }
}
