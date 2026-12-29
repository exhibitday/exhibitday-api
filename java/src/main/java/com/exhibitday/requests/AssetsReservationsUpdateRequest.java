// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for assets.reservations.update. */
public final class AssetsReservationsUpdateRequest extends RequestValues {
    /** Required. The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
    public AssetsReservationsUpdateRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsReservationsUpdateRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** Required. The reservation’s ID. */
    public AssetsReservationsUpdateRequest id(Long value) { put("id", value); return this; }

    public AssetsReservationsUpdateRequest id(long value) { put("id", value); return this; }

    /** A new Event for this reservation, or null for Other Purpose. */
    public AssetsReservationsUpdateRequest newEventId(Long value) { put("new_event_id", value); return this; }

    public AssetsReservationsUpdateRequest newEventId(long value) { put("new_event_id", value); return this; }

    /** A replacement checkout date. */
    public AssetsReservationsUpdateRequest reservationDate(String value) { put("reservation_date", value); return this; }

    /** A replacement checkout date. */
    public AssetsReservationsUpdateRequest reservationDate(LocalDate value) { put("reservation_date", value); return this; }

    /** The reservation’s return date. */
    public AssetsReservationsUpdateRequest returnDate(String value) { put("return_date", value); return this; }

    /** The reservation’s return date. */
    public AssetsReservationsUpdateRequest returnDate(LocalDate value) { put("return_date", value); return this; }

    /** The Storage Location from which to reserve Collateral. */
    public AssetsReservationsUpdateRequest storageLocationId(Long value) { put("storage_location_id", value); return this; }

    public AssetsReservationsUpdateRequest storageLocationId(long value) { put("storage_location_id", value); return this; }

    /** The quantity of Collateral to reserve. */
    public AssetsReservationsUpdateRequest quantity(BigDecimal value) { put("quantity", value); return this; }

    /** The Shipping Logistics choice. Omit to keep the current choice. */
    public AssetsReservationsUpdateRequest shippingLogisticsId(Long value) { put("shipping_logistics_id", value); return this; }

    public AssetsReservationsUpdateRequest shippingLogisticsId(long value) { put("shipping_logistics_id", value); return this; }

    /** Reservation Notes, or the description of an Other Purpose reservation. */
    public AssetsReservationsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** Whether to flag this reservation. */
    public AssetsReservationsUpdateRequest isFlagged(Boolean value) { put("is_flagged", value); return this; }

    /** Whether to star this reservation. */
    public AssetsReservationsUpdateRequest isStarred(Boolean value) { put("is_starred", value); return this; }

    /** Whether to mark this reservation as checked. */
    public AssetsReservationsUpdateRequest isChecked(Boolean value) { put("is_checked", value); return this; }

    /** The complete Optional Accessory selection for a Capital reservation. */
    public AssetsReservationsUpdateRequest optionalAccessories(List<AssetsReservationsOptionalAccessoriesInputItem> value) { put("optional_accessories", value); return this; }

    /** Whether to notify eligible followers about a meaningful reservation change. */
    public AssetsReservationsUpdateRequest notifyReservationUpdate(Boolean value) { put("notify_reservation_update", value); return this; }

    /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
    public AssetsReservationsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsUpdateRequest clear(String name) { put(name, null); return this; }
}
