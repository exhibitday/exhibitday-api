// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.checkAvailability. */
public final class AssetsCheckAvailabilityRequest extends RequestValues {
    /** The first day of the proposed Capital reservation. */
    public AssetsCheckAvailabilityRequest startDate(String value) { put("start_date", value); return this; }

    /** The first day of the proposed Capital reservation. */
    public AssetsCheckAvailabilityRequest startDate(LocalDate value) { put("start_date", value); return this; }

    /** The return date of the proposed Capital reservation. */
    public AssetsCheckAvailabilityRequest endDate(String value) { put("end_date", value); return this; }

    /** The return date of the proposed Capital reservation. */
    public AssetsCheckAvailabilityRequest endDate(LocalDate value) { put("end_date", value); return this; }

    /** The date on which to check Collateral quantity. */
    public AssetsCheckAvailabilityRequest asOfDate(String value) { put("as_of_date", value); return this; }

    /** The date on which to check Collateral quantity. */
    public AssetsCheckAvailabilityRequest asOfDate(LocalDate value) { put("as_of_date", value); return this; }

    /** A Storage Location to restrict the Collateral quantity check to. */
    public AssetsCheckAvailabilityRequest storageLocationId(Long value) { put("storage_location_id", value); return this; }

    public AssetsCheckAvailabilityRequest storageLocationId(long value) { put("storage_location_id", value); return this; }

    /** The existing reservation being edited, to exclude from this check. */
    public AssetsCheckAvailabilityRequest excludedReservationId(Long value) { put("excluded_reservation_id", value); return this; }

    public AssetsCheckAvailabilityRequest excludedReservationId(long value) { put("excluded_reservation_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsCheckAvailabilityRequest clear(String name) { put(name, null); return this; }
}
