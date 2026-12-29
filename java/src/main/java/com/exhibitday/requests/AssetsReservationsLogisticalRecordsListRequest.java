// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Values for assets.reservations.logisticalRecords.list. */
public final class AssetsReservationsLogisticalRecordsListRequest extends RequestValues {
    /** Only return the record with this ID on the selected reservation. */
    public AssetsReservationsLogisticalRecordsListRequest filterByLogisticalRecordId(Long value) { put("filter_by_logistical_record_id", value); return this; }

    public AssetsReservationsLogisticalRecordsListRequest filterByLogisticalRecordId(long value) { put("filter_by_logistical_record_id", value); return this; }

    /** Only return records with this Record Type ID. */
    public AssetsReservationsLogisticalRecordsListRequest filterByRecordTypeId(Long value) { put("filter_by_record_type_id", value); return this; }

    public AssetsReservationsLogisticalRecordsListRequest filterByRecordTypeId(long value) { put("filter_by_record_type_id", value); return this; }

    /** Only return records dated on or after this date. */
    public AssetsReservationsLogisticalRecordsListRequest filterByRecordDateGreaterThanOrEqualTo(String value) { put("filter_by_record_date_greater_than_or_equal_to", value); return this; }

    /** Only return records dated on or after this date. */
    public AssetsReservationsLogisticalRecordsListRequest filterByRecordDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_record_date_greater_than_or_equal_to", value); return this; }

    /** Only return records dated on or before this date. */
    public AssetsReservationsLogisticalRecordsListRequest filterByRecordDateSmallerThanOrEqualTo(String value) { put("filter_by_record_date_smaller_than_or_equal_to", value); return this; }

    /** Only return records dated on or before this date. */
    public AssetsReservationsLogisticalRecordsListRequest filterByRecordDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_record_date_smaller_than_or_equal_to", value); return this; }

    /** Order records by record date, creation time or ID. Omit for record date ascending. Date and time ties use ID ascending. Unsupported values are refused. */
    public AssetsReservationsLogisticalRecordsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of matching records to return. */
    public AssetsReservationsLogisticalRecordsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsReservationsLogisticalRecordsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching records to skip. */
    public AssetsReservationsLogisticalRecordsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsReservationsLogisticalRecordsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsLogisticalRecordsListRequest clear(String name) { put(name, null); return this; }
}
