// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.inventoryAdjustments.get. */
public final class AssetsInventoryAdjustmentsGetRequest extends RequestValues {
    /** Set to `true` to include a `record_revision` for checking a later update. */
    public AssetsInventoryAdjustmentsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
