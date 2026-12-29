// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for assets.reservations.create. */
public final class AssetsReservationsCreateRequest extends RequestValues {
    /** Required. The type of Asset to reserve. Capital tracks one item; Collateral tracks quantities. Supply this with the Asset ID. */
    public AssetsReservationsCreateRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsReservationsCreateRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** Required. The ID of the Asset to reserve. */
    public AssetsReservationsCreateRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsReservationsCreateRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. The checkout date. */
    public AssetsReservationsCreateRequest reservationDate(String value) { put("reservation_date", value); return this; }

    /** Required. The checkout date. */
    public AssetsReservationsCreateRequest reservationDate(LocalDate value) { put("reservation_date", value); return this; }

    /** The Event for the new reservation. */
    public AssetsReservationsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public AssetsReservationsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** The reservation’s return date. */
    public AssetsReservationsCreateRequest returnDate(String value) { put("return_date", value); return this; }

    /** The reservation’s return date. */
    public AssetsReservationsCreateRequest returnDate(LocalDate value) { put("return_date", value); return this; }

    /** The Storage Location from which to reserve Collateral. */
    public AssetsReservationsCreateRequest storageLocationId(Long value) { put("storage_location_id", value); return this; }

    public AssetsReservationsCreateRequest storageLocationId(long value) { put("storage_location_id", value); return this; }

    /** The quantity of Collateral to reserve. */
    public AssetsReservationsCreateRequest quantity(BigDecimal value) { put("quantity", value); return this; }

    /** The Shipping Logistics choice. Omit for Unspecified. */
    public AssetsReservationsCreateRequest shippingLogisticsId(Long value) { put("shipping_logistics_id", value); return this; }

    public AssetsReservationsCreateRequest shippingLogisticsId(long value) { put("shipping_logistics_id", value); return this; }

    /** Reservation Notes, or the description of an Other Purpose reservation. */
    public AssetsReservationsCreateRequest notes(String value) { put("notes", value); return this; }

    /** Whether to flag this reservation. */
    public AssetsReservationsCreateRequest isFlagged(Boolean value) { put("is_flagged", value); return this; }

    /** Whether to star this reservation. */
    public AssetsReservationsCreateRequest isStarred(Boolean value) { put("is_starred", value); return this; }

    /** Whether to mark this reservation as checked. */
    public AssetsReservationsCreateRequest isChecked(Boolean value) { put("is_checked", value); return this; }

    /** The complete Optional Accessory selection for a Capital reservation. */
    public AssetsReservationsCreateRequest optionalAccessories(List<AssetsReservationsOptionalAccessoriesInputItem> value) { put("optional_accessories", value); return this; }

    /** Whether to notify eligible Storage Location followers. */
    public AssetsReservationsCreateRequest notifyNewReservation(Boolean value) { put("notify_new_reservation", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsCreateRequest clear(String name) { put(name, null); return this; }
}
