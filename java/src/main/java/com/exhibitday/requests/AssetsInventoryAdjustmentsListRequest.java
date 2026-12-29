// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.inventoryAdjustments.list. */
public final class AssetsInventoryAdjustmentsListRequest extends RequestValues {
    /** Only return this manual inventory adjustment. */
    public AssetsInventoryAdjustmentsListRequest filterByInventoryAdjustmentId(Long value) { put("filter_by_inventory_adjustment_id", value); return this; }

    public AssetsInventoryAdjustmentsListRequest filterByInventoryAdjustmentId(long value) { put("filter_by_inventory_adjustment_id", value); return this; }

    /** Only return adjustments for this Collateral item. */
    public AssetsInventoryAdjustmentsListRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public AssetsInventoryAdjustmentsListRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Only return adjustments at this Storage Location. */
    public AssetsInventoryAdjustmentsListRequest filterByStorageLocationId(Long value) { put("filter_by_storage_location_id", value); return this; }

    public AssetsInventoryAdjustmentsListRequest filterByStorageLocationId(long value) { put("filter_by_storage_location_id", value); return this; }

    /** Only return adjustments effective on or after this date. */
    public AssetsInventoryAdjustmentsListRequest filterByEffectiveDateGreaterThanOrEqualTo(String value) { put("filter_by_effective_date_greater_than_or_equal_to", value); return this; }

    /** Only return adjustments effective on or after this date. */
    public AssetsInventoryAdjustmentsListRequest filterByEffectiveDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_effective_date_greater_than_or_equal_to", value); return this; }

    /** Only return adjustments effective on or before this date. */
    public AssetsInventoryAdjustmentsListRequest filterByEffectiveDateSmallerThanOrEqualTo(String value) { put("filter_by_effective_date_smaller_than_or_equal_to", value); return this; }

    /** Only return adjustments effective on or before this date. */
    public AssetsInventoryAdjustmentsListRequest filterByEffectiveDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_effective_date_smaller_than_or_equal_to", value); return this; }

    /** Order adjustments by effective date, creation time or ID. Omit for effective date ascending. Date and time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public AssetsInventoryAdjustmentsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of matching adjustments to return. */
    public AssetsInventoryAdjustmentsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsInventoryAdjustmentsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching adjustments to skip. */
    public AssetsInventoryAdjustmentsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsInventoryAdjustmentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsInventoryAdjustmentsListRequest clear(String name) { put(name, null); return this; }
}
