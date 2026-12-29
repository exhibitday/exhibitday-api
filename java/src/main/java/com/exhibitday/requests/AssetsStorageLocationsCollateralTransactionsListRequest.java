// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.storageLocations.collateralTransactions.list. */
public final class AssetsStorageLocationsCollateralTransactionsListRequest extends RequestValues {
    /** Only return transactions for this Collateral item. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public AssetsStorageLocationsCollateralTransactionsListRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Only return transactions for Assets with the selected status. Omit to include both Active and Archived Assets. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByAssetStatusId(Long value) { put("filter_by_asset_status_id", value); return this; }

    public AssetsStorageLocationsCollateralTransactionsListRequest filterByAssetStatusId(long value) { put("filter_by_asset_status_id", value); return this; }

    /** Only return transactions for Assets whose names contain this text. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByAssetNameContainsText(String value) { put("filter_by_asset_name_contains_text", value); return this; }

    /** Choose Event reservations or manual inventory changes. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByEventReservationsOnly(Boolean value) { put("filter_by_event_reservations_only", value); return this; }

    /** Only return transactions effective on or after this date. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByEffectiveDateGreaterThanOrEqualTo(String value) { put("filter_by_effective_date_greater_than_or_equal_to", value); return this; }

    /** Only return transactions effective on or after this date. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByEffectiveDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_effective_date_greater_than_or_equal_to", value); return this; }

    /** Only return transactions effective on or before this date. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByEffectiveDateSmallerThanOrEqualTo(String value) { put("filter_by_effective_date_smaller_than_or_equal_to", value); return this; }

    /** Only return transactions effective on or before this date. */
    public AssetsStorageLocationsCollateralTransactionsListRequest filterByEffectiveDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_effective_date_smaller_than_or_equal_to", value); return this; }

    /** Order transactions by effective date or ID. Omit for effective date descending. Date ties use ID in the same direction. Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public AssetsStorageLocationsCollateralTransactionsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of matching transactions to return. */
    public AssetsStorageLocationsCollateralTransactionsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsStorageLocationsCollateralTransactionsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching transactions to skip. */
    public AssetsStorageLocationsCollateralTransactionsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsStorageLocationsCollateralTransactionsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsStorageLocationsCollateralTransactionsListRequest clear(String name) { put(name, null); return this; }
}
