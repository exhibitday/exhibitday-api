// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.reservations.logisticalRecords.create. */
public final class AssetsReservationsLogisticalRecordsCreateRequest extends RequestValues {
    /** Required. The reservation's Asset type. Capital tracks one item; Collateral tracks quantities. Supply the type even when you know the reservation ID. */
    public AssetsReservationsLogisticalRecordsCreateRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsReservationsLogisticalRecordsCreateRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** Required. The ID of the reservation for the selected Asset type. */
    public AssetsReservationsLogisticalRecordsCreateRequest reservationId(Long value) { put("reservation_id", value); return this; }

    public AssetsReservationsLogisticalRecordsCreateRequest reservationId(long value) { put("reservation_id", value); return this; }

    /** Required. The current Record Type ID for this Logistical Record. */
    public AssetsReservationsLogisticalRecordsCreateRequest recordTypeId(Long value) { put("record_type_id", value); return this; }

    public AssetsReservationsLogisticalRecordsCreateRequest recordTypeId(long value) { put("record_type_id", value); return this; }

    /** Required. The date when this logistical action took place. */
    public AssetsReservationsLogisticalRecordsCreateRequest recordDate(String value) { put("record_date", value); return this; }

    /** Required. The date when this logistical action took place. */
    public AssetsReservationsLogisticalRecordsCreateRequest recordDate(LocalDate value) { put("record_date", value); return this; }

    /** A short description of the Logistical Record. */
    public AssetsReservationsLogisticalRecordsCreateRequest description(String value) { put("description", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsLogisticalRecordsCreateRequest clear(String name) { put(name, null); return this; }
}
