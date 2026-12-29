// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.reservations.logisticalRecords.delete. */
public final class AssetsReservationsLogisticalRecordsDeleteRequest extends RequestValues {
    /** The record_revision from the reservation's Info response. Include it to delete the record only if that reservation and its Logistical Records are unchanged since your read. Omit it to skip this check. */
    public AssetsReservationsLogisticalRecordsDeleteRequest expectedRevision(String value) { put("expected_revision", value); return this; }
}
