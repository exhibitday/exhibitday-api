// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for assets.inventoryAdjustments.update. */
public final class AssetsInventoryAdjustmentsUpdateRequest extends RequestValues {
    /** Required. The ID of the manual inventory adjustment you want to update. */
    public AssetsInventoryAdjustmentsUpdateRequest id(Long value) { put("id", value); return this; }

    public AssetsInventoryAdjustmentsUpdateRequest id(long value) { put("id", value); return this; }

    /** The date the adjustment affects inventory. Omit to keep the saved date and any previously stored time of day. */
    public AssetsInventoryAdjustmentsUpdateRequest effectiveDate(String value) { put("effective_date", value); return this; }

    /** The date the adjustment affects inventory. Omit to keep the saved date and any previously stored time of day. */
    public AssetsInventoryAdjustmentsUpdateRequest effectiveDate(LocalDate value) { put("effective_date", value); return this; }

    /** The ID of the Storage Location for the adjustment. To move the adjustment, choose another Storage Location in your workspace. */
    public AssetsInventoryAdjustmentsUpdateRequest storageLocationId(Long value) { put("storage_location_id", value); return this; }

    public AssetsInventoryAdjustmentsUpdateRequest storageLocationId(long value) { put("storage_location_id", value); return this; }

    /** The corrected number of units for this adjustment. Use `is_increase` to set the direction. */
    public AssetsInventoryAdjustmentsUpdateRequest quantity(BigDecimal value) { put("quantity", value); return this; }

    /** Set to `true` for an inventory increase or `false` for a decrease. Omit to keep the saved direction. */
    public AssetsInventoryAdjustmentsUpdateRequest isIncrease(Boolean value) { put("is_increase", value); return this; }

    /** The reason for the adjustment, in plain text. An older description that exceeds a limit can retain its existing length. */
    public AssetsInventoryAdjustmentsUpdateRequest description(String value) { put("description", value); return this; }

    /** The Shipping Logistics choice. Omit to keep the current choice. */
    public AssetsInventoryAdjustmentsUpdateRequest shippingLogisticsId(Long value) { put("shipping_logistics_id", value); return this; }

    public AssetsInventoryAdjustmentsUpdateRequest shippingLogisticsId(long value) { put("shipping_logistics_id", value); return this; }

    /** Set to `true` to flag the adjustment or `false` to remove the flag. */
    public AssetsInventoryAdjustmentsUpdateRequest isFlagged(Boolean value) { put("is_flagged", value); return this; }

    /** Set to `true` to star the adjustment or `false` to remove the star. */
    public AssetsInventoryAdjustmentsUpdateRequest isStarred(Boolean value) { put("is_starred", value); return this; }

    /** Set to `true` to mark the adjustment as checked or `false` to uncheck it. */
    public AssetsInventoryAdjustmentsUpdateRequest isChecked(Boolean value) { put("is_checked", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public AssetsInventoryAdjustmentsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsInventoryAdjustmentsUpdateRequest clear(String name) { put(name, null); return this; }
}
