// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for assets.reservations.cancel. */
public final class AssetsReservationsCancelRequest extends RequestValues {
    /** Required. The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
    public AssetsReservationsCancelRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsReservationsCancelRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** Required. The reservation’s ID. */
    public AssetsReservationsCancelRequest id(Long value) { put("id", value); return this; }

    public AssetsReservationsCancelRequest id(long value) { put("id", value); return this; }

    /** The exact outcome value to apply from the current options response. */
    public AssetsReservationsCancelRequest inventoryOutcome(String value) { put("inventory_outcome", value); return this; }

    /** The quantity actually returned. */
    public AssetsReservationsCancelRequest returnQuantity(BigDecimal value) { put("return_quantity", value); return this; }

    /** The actual return date. */
    public AssetsReservationsCancelRequest returnDate(String value) { put("return_date", value); return this; }

    /** The actual return date. */
    public AssetsReservationsCancelRequest returnDate(LocalDate value) { put("return_date", value); return this; }

    /** The Storage Location receiving the return. */
    public AssetsReservationsCancelRequest receivingStorageLocationId(Long value) { put("receiving_storage_location_id", value); return this; }

    public AssetsReservationsCancelRequest receivingStorageLocationId(long value) { put("receiving_storage_location_id", value); return this; }

    /** Whether to notify eligible followers of the affected locations. */
    public AssetsReservationsCancelRequest notifyReservationCancellation(Boolean value) { put("notify_reservation_cancellation", value); return this; }

    /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
    public AssetsReservationsCancelRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsCancelRequest clear(String name) { put(name, null); return this; }
}
