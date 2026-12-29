// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.storageLocations.capitalAssets.list. */
public final class AssetsStorageLocationsCapitalAssetsListRequest extends RequestValues {
    /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Only include Capital Assets with the selected status. Omit to include both Active and Archived Assets. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetStatusId(Long value) { put("filter_by_asset_status_id", value); return this; }

    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetStatusId(long value) { put("filter_by_asset_status_id", value); return this; }

    /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetNameContainsText(String value) { put("filter_by_asset_name_contains_text", value); return this; }

    /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByAssetTag(String value) { put("filter_by_asset_tag", value); return this; }

    /** The value to match in integration metadata field 1. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByIntegrationMetadataField1(String value) { put("filter_by_integration_metadata_field_1", value); return this; }

    /** The value to match in integration metadata field 2. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByIntegrationMetadataField2(String value) { put("filter_by_integration_metadata_field_2", value); return this; }

    /** The value to match in integration metadata field 3. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByIntegrationMetadataField3(String value) { put("filter_by_integration_metadata_field_3", value); return this; }

    /** The value to match in integration metadata field 4. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByIntegrationMetadataField4(String value) { put("filter_by_integration_metadata_field_4", value); return this; }

    /** The value to match in integration metadata field 5. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByIntegrationMetadataField5(String value) { put("filter_by_integration_metadata_field_5", value); return this; }

    /** The ID of a visible Asset text or dropdown custom field in your workspace. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByCustomFieldValueSettingId(Long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    public AssetsStorageLocationsCapitalAssetsListRequest filterByCustomFieldValueSettingId(long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. An empty value matches Assets with no value saved for the field. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByCustomFieldValueSettingValue(String value) { put("filter_by_custom_field_value_setting_value", value); return this; }

    /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByCustomFieldValueSettingMatch(String value) { put("filter_by_custom_field_value_setting_match", value); return this; }

    /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** The earliest reservation return date. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationReturnDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** The earliest reservation return date. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationReturnDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** The latest reservation return date. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationReturnDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** The latest reservation return date. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationReturnDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationOverlapsStartDate(String value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationOverlapsStartDate(LocalDate value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationOverlapsEndDate(String value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsStorageLocationsCapitalAssetsListRequest filterByReservationOverlapsEndDate(LocalDate value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
    public AssetsStorageLocationsCapitalAssetsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Maximum number of Assets to return. Omit to return all remaining matches. */
    public AssetsStorageLocationsCapitalAssetsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsStorageLocationsCapitalAssetsListRequest limit(long value) { put("$limit", value); return this; }

    /** Number of matching Assets to skip. */
    public AssetsStorageLocationsCapitalAssetsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsStorageLocationsCapitalAssetsListRequest offset(long value) { put("$offset", value); return this; }

    /** Set to `true` to include all reservations you can access for each full Asset result. */
    public AssetsStorageLocationsCapitalAssetsListRequest hydrateReservations(Boolean value) { put("hydrate_reservations", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsStorageLocationsCapitalAssetsListRequest clear(String name) { put(name, null); return this; }
}
