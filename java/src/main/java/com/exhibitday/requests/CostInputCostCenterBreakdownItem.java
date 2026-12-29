// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Part of a request. */
public final class CostInputCostCenterBreakdownItem extends RequestValues {
    public CostInputCostCenterBreakdownItem costCenterId(Long value) { put("cost_center_id", value); return this; }

    public CostInputCostCenterBreakdownItem costCenterId(long value) { put("cost_center_id", value); return this; }

    /** Required.  */
    public CostInputCostCenterBreakdownItem charge(BigDecimal value) { put("charge", value); return this; }

    /** Optional and read-only: the cost center name a read returns, so a cost can be sent back unchanged. It is ignored; the line is saved by cost_center_id, and a name that doesn't match that cost center is explained in a warning. */
    public CostInputCostCenterBreakdownItem costCenter(String value) { put("cost_center", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public CostInputCostCenterBreakdownItem clear(String name) { put(name, null); return this; }
}
