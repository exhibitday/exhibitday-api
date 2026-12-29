// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Part of a request. */
public final class AssetCostInput extends RequestValues {
    /** A cost with no cost center split. */
    public static AssetCostInput of(BigDecimal amount) { return new AssetCostInput().amount(amount); }

    /** Required.  */
    public AssetCostInput amount(BigDecimal value) { put("amount", value); return this; }
}
