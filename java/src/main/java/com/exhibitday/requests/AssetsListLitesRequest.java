// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.listLites. */
public final class AssetsListLitesRequest extends RequestValues {
    /** The ID of the Asset you want to retrieve. The result is still a list. For a single Asset object, use `GET /v1/assets/info` with `id`. */
    public AssetsListLitesRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public AssetsListLitesRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Include Assets of the selected type. Capital tracks individual items, such as display stands. Collateral tracks quantities, such as brochures. Omit to include both types. */
    public AssetsListLitesRequest filterByAssetTypeId(Long value) { put("filter_by_asset_type_id", value); return this; }

    public AssetsListLitesRequest filterByAssetTypeId(long value) { put("filter_by_asset_type_id", value); return this; }

    /** Include Assets with the selected status. Omit to include both Active and Archived Assets. */
    public AssetsListLitesRequest filterByAssetStatusId(Long value) { put("filter_by_asset_status_id", value); return this; }

    public AssetsListLitesRequest filterByAssetStatusId(long value) { put("filter_by_asset_status_id", value); return this; }

    /** Text to find anywhere in the Asset name. Letter case, accents and spaces before or after your text are ignored. `%`, `_` and square brackets are treated as literal characters. */
    public AssetsListLitesRequest filterByAssetNameContainsText(String value) { put("filter_by_asset_name_contains_text", value); return this; }

    /** The whole Asset tag to match. Letter case, accents and spaces before or after the tag are ignored. */
    public AssetsListLitesRequest filterByAssetTag(String value) { put("filter_by_asset_tag", value); return this; }

    /** Include Capital Assets whose saved default Storage Location is this ID. Collateral/Multi-quantity items don't have a default Storage Location, so they are never included when you use this filter. To check stock or availability at a location, use `GET /v1/assets/availability`. */
    public AssetsListLitesRequest filterByDefaultStorageLocationId(Long value) { put("filter_by_default_storage_location_id", value); return this; }

    public AssetsListLitesRequest filterByDefaultStorageLocationId(long value) { put("filter_by_default_storage_location_id", value); return this; }

    /** The value to match in integration metadata field 1. */
    public AssetsListLitesRequest filterByIntegrationMetadataField1(String value) { put("filter_by_integration_metadata_field_1", value); return this; }

    /** The value to match in integration metadata field 2. */
    public AssetsListLitesRequest filterByIntegrationMetadataField2(String value) { put("filter_by_integration_metadata_field_2", value); return this; }

    /** The value to match in integration metadata field 3. */
    public AssetsListLitesRequest filterByIntegrationMetadataField3(String value) { put("filter_by_integration_metadata_field_3", value); return this; }

    /** The value to match in integration metadata field 4. */
    public AssetsListLitesRequest filterByIntegrationMetadataField4(String value) { put("filter_by_integration_metadata_field_4", value); return this; }

    /** The value to match in integration metadata field 5. */
    public AssetsListLitesRequest filterByIntegrationMetadataField5(String value) { put("filter_by_integration_metadata_field_5", value); return this; }

    /** The ID of an Asset text or dropdown custom field in your workspace. `GET /v1/references/asset_custom_fields` marks these fields as filterable; hidden fields can be used. */
    public AssetsListLitesRequest filterByCustomFieldValueSettingId(Long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    public AssetsListLitesRequest filterByCustomFieldValueSettingId(long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    /** The value to match in the selected field: the whole saved value, or part of it with `filter_by_custom_field_value_setting_match=contains`. Letter case, accents and surrounding spaces are ignored. Send an empty value, or leave it out, to find Assets with no value saved for the field. */
    public AssetsListLitesRequest filterByCustomFieldValueSettingValue(String value) { put("filter_by_custom_field_value_setting_value", value); return this; }

    /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. */
    public AssetsListLitesRequest filterByCustomFieldValueSettingMatch(String value) { put("filter_by_custom_field_value_setting_match", value); return this; }

    /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
    public AssetsListLitesRequest filterByReservationDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** The earliest checkout date for Capital Assets or the earliest Reservation Date for Collateral. */
    public AssetsListLitesRequest filterByReservationDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
    public AssetsListLitesRequest filterByReservationDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** The latest checkout date for Capital Assets or the latest Reservation Date for Collateral. */
    public AssetsListLitesRequest filterByReservationDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** The earliest reservation return date. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationReturnDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** The earliest reservation return date. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationReturnDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** The latest reservation return date. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationReturnDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** The latest reservation return date. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationReturnDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationOverlapsStartDate(String value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The first day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationOverlapsStartDate(LocalDate value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationOverlapsEndDate(String value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** The last day of the period you want to check. Send both overlap dates. Capital Assets only. */
    public AssetsListLitesRequest filterByReservationOverlapsEndDate(LocalDate value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** Order Assets by name, creation time or ID. Omit for name ascending. Name and creation-time ties use the lower Asset ID first. Unsupported values are refused. */
    public AssetsListLitesRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of Assets to return. Omit to return all remaining matches. */
    public AssetsListLitesRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsListLitesRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching Assets to skip. For the next page, add the number of Assets you received to the current offset. */
    public AssetsListLitesRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsListLitesRequest offset(long value) { put("$offset", value); return this; }

    /** Set to `true` to include all reservations you can access for each full Asset result. */
    public AssetsListLitesRequest hydrateReservations(Boolean value) { put("hydrate_reservations", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsListLitesRequest clear(String name) { put(name, null); return this; }
}
