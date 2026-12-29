// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.reservations.logisticalRecords.update. */
public final class AssetsReservationsLogisticalRecordsUpdateRequest extends RequestValues {
    /** Required. The ID of the Logistical Record. */
    public AssetsReservationsLogisticalRecordsUpdateRequest id(Long value) { put("id", value); return this; }

    public AssetsReservationsLogisticalRecordsUpdateRequest id(long value) { put("id", value); return this; }

    /** The current Record Type ID for this Logistical Record. */
    public AssetsReservationsLogisticalRecordsUpdateRequest recordTypeId(Long value) { put("record_type_id", value); return this; }

    public AssetsReservationsLogisticalRecordsUpdateRequest recordTypeId(long value) { put("record_type_id", value); return this; }

    /** The date when this logistical action took place. */
    public AssetsReservationsLogisticalRecordsUpdateRequest recordDate(String value) { put("record_date", value); return this; }

    /** The date when this logistical action took place. */
    public AssetsReservationsLogisticalRecordsUpdateRequest recordDate(LocalDate value) { put("record_date", value); return this; }

    /** A short description of the Logistical Record. */
    public AssetsReservationsLogisticalRecordsUpdateRequest description(String value) { put("description", value); return this; }

    /** The record_revision from the reservation's Info response. Include it to avoid overwriting changes to that reservation or its Logistical Records. Omit it to skip this check. */
    public AssetsReservationsLogisticalRecordsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsLogisticalRecordsUpdateRequest clear(String name) { put(name, null); return this; }
}
