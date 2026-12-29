// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.reservations.list. */
public final class AssetsReservationsListRequest extends RequestValues {
    /** Only return this reservation for the selected type. */
    public AssetsReservationsListRequest filterByReservationId(Long value) { put("filter_by_reservation_id", value); return this; }

    public AssetsReservationsListRequest filterByReservationId(long value) { put("filter_by_reservation_id", value); return this; }

    /** Only return reservations for this Asset. */
    public AssetsReservationsListRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public AssetsReservationsListRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Return records for this Event only. Omit for all readable Events in your workspace. */
    public AssetsReservationsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public AssetsReservationsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Set to `true` to load Optional Accessories and quantities for each Capital reservation. */
    public AssetsReservationsListRequest hydrateOptionalAccessories(Boolean value) { put("hydrate_optional_accessories", value); return this; }

    /** Set to `true` to load Logistical Records for each returned reservation. */
    public AssetsReservationsListRequest hydrateLogisticalRecords(Boolean value) { put("hydrate_logistical_records", value); return this; }

    /** Set to `true` to load attachment metadata you can read for each returned reservation. */
    public AssetsReservationsListRequest hydrateAttachmentMetadata(Boolean value) { put("hydrate_attachment_metadata", value); return this; }

    /** Only return reservations with this Shipping Logistics ID. */
    public AssetsReservationsListRequest filterByShippingLogisticsId(Long value) { put("filter_by_shipping_logistics_id", value); return this; }

    public AssetsReservationsListRequest filterByShippingLogisticsId(long value) { put("filter_by_shipping_logistics_id", value); return this; }

    /** Only return reservations matching this flag status. */
    public AssetsReservationsListRequest filterByIsFlagged(Boolean value) { put("filter_by_is_flagged", value); return this; }

    /** Only return reservations matching this star status. */
    public AssetsReservationsListRequest filterByIsStarred(Boolean value) { put("filter_by_is_starred", value); return this; }

    /** Only return reservations matching this checked status. */
    public AssetsReservationsListRequest filterByIsChecked(Boolean value) { put("filter_by_is_checked", value); return this; }

    /** Only return reservations dated on or after this date. */
    public AssetsReservationsListRequest filterByReservationDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** Only return reservations dated on or after this date. */
    public AssetsReservationsListRequest filterByReservationDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_greater_than_or_equal_to", value); return this; }

    /** Only return reservations dated on or before this date. */
    public AssetsReservationsListRequest filterByReservationDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** Only return reservations dated on or before this date. */
    public AssetsReservationsListRequest filterByReservationDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_date_smaller_than_or_equal_to", value); return this; }

    /** Only return Capital reservations with a saved Return Date on or after this date. */
    public AssetsReservationsListRequest filterByReservationReturnDateGreaterThanOrEqualTo(String value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** Only return Capital reservations with a saved Return Date on or after this date. */
    public AssetsReservationsListRequest filterByReservationReturnDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_greater_than_or_equal_to", value); return this; }

    /** Only return Capital reservations with a saved Return Date on or before this date. */
    public AssetsReservationsListRequest filterByReservationReturnDateSmallerThanOrEqualTo(String value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** Only return Capital reservations with a saved Return Date on or before this date. */
    public AssetsReservationsListRequest filterByReservationReturnDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_reservation_return_date_smaller_than_or_equal_to", value); return this; }

    /** The first date of a period that a Capital reservation must overlap. */
    public AssetsReservationsListRequest filterByReservationOverlapsStartDate(String value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The first date of a period that a Capital reservation must overlap. */
    public AssetsReservationsListRequest filterByReservationOverlapsStartDate(LocalDate value) { put("filter_by_reservation_overlaps_start_date", value); return this; }

    /** The last date of the overlap period. */
    public AssetsReservationsListRequest filterByReservationOverlapsEndDate(String value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** The last date of the overlap period. */
    public AssetsReservationsListRequest filterByReservationOverlapsEndDate(LocalDate value) { put("filter_by_reservation_overlaps_end_date", value); return this; }

    /** The maximum number of matching reservations to return. */
    public AssetsReservationsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsReservationsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching reservations to skip. */
    public AssetsReservationsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsReservationsListRequest offset(long value) { put("$offset", value); return this; }

    /** Order reservations by reservation date, creation time or ID. Omit for reservation date ascending. Date and time ties use ID ascending. Unsupported values are refused. */
    public AssetsReservationsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public AssetsReservationsListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsListRequest clear(String name) { put(name, null); return this; }
}
