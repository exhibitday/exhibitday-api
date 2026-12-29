// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.inventoryAdjustments.delete. */
public final class AssetsInventoryAdjustmentsDeleteRequest extends RequestValues {
    /** The record_revision returned when you retrieved this adjustment. Include it to delete the adjustment only if it is unchanged since that read. Omit it to skip this check. */
    public AssetsInventoryAdjustmentsDeleteRequest expectedRevision(String value) { put("expected_revision", value); return this; }
}
