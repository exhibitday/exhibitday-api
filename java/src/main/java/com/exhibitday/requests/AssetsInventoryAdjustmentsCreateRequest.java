// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for assets.inventoryAdjustments.create. */
public final class AssetsInventoryAdjustmentsCreateRequest extends RequestValues {
    /** Required. The ID of the Active Collateral/Multi-quantity item whose inventory you want to adjust. Capital Assets are not accepted. */
    public AssetsInventoryAdjustmentsCreateRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsInventoryAdjustmentsCreateRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. The size of the increase or decrease. */
    public AssetsInventoryAdjustmentsCreateRequest quantity(BigDecimal value) { put("quantity", value); return this; }

    /** Required. Set to `true` to add stock, or `false` to remove stock. */
    public AssetsInventoryAdjustmentsCreateRequest isIncrease(Boolean value) { put("is_increase", value); return this; }

    /** Required. The description explaining this inventory change. */
    public AssetsInventoryAdjustmentsCreateRequest description(String value) { put("description", value); return this; }

    /** Set to `true` to use today, or `false` when choosing an Effective Date. */
    public AssetsInventoryAdjustmentsCreateRequest isEffectiveImmediately(Boolean value) { put("is_effective_immediately", value); return this; }

    /** The date when this inventory change should take effect. */
    public AssetsInventoryAdjustmentsCreateRequest effectiveDate(String value) { put("effective_date", value); return this; }

    /** The date when this inventory change should take effect. */
    public AssetsInventoryAdjustmentsCreateRequest effectiveDate(LocalDate value) { put("effective_date", value); return this; }

    /** The Storage Location for this inventory change. */
    public AssetsInventoryAdjustmentsCreateRequest storageLocationId(Long value) { put("storage_location_id", value); return this; }

    public AssetsInventoryAdjustmentsCreateRequest storageLocationId(long value) { put("storage_location_id", value); return this; }

    /** The name of a new Storage Location for this increase. */
    public AssetsInventoryAdjustmentsCreateRequest newStorageLocationName(String value) { put("new_storage_location_name", value); return this; }

    /** The full street address of the new Storage Location. */
    public AssetsInventoryAdjustmentsCreateRequest newStorageLocationAddress(String value) { put("new_storage_location_address", value); return this; }

    /** The Shipping Logistics choice to record for this adjustment. Omit for Unspecified. */
    public AssetsInventoryAdjustmentsCreateRequest shippingLogisticsId(Long value) { put("shipping_logistics_id", value); return this; }

    public AssetsInventoryAdjustmentsCreateRequest shippingLogisticsId(long value) { put("shipping_logistics_id", value); return this; }

    /** Whether to flag this inventory entry. */
    public AssetsInventoryAdjustmentsCreateRequest isFlagged(Boolean value) { put("is_flagged", value); return this; }

    /** Whether to star this inventory entry. */
    public AssetsInventoryAdjustmentsCreateRequest isStarred(Boolean value) { put("is_starred", value); return this; }

    /** Whether to mark this inventory entry as checked. */
    public AssetsInventoryAdjustmentsCreateRequest isChecked(Boolean value) { put("is_checked", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsInventoryAdjustmentsCreateRequest clear(String name) { put(name, null); return this; }
}
