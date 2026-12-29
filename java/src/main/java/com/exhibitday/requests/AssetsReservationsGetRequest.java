// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.reservations.get. */
public final class AssetsReservationsGetRequest extends RequestValues {
    /** Set to `false` to skip the Capital reservation’s Optional Accessories and quantities. */
    public AssetsReservationsGetRequest hydrateOptionalAccessories(Boolean value) { put("hydrate_optional_accessories", value); return this; }

    /** Set to `false` to skip the reservation’s Logistical Records. */
    public AssetsReservationsGetRequest hydrateLogisticalRecords(Boolean value) { put("hydrate_logistical_records", value); return this; }

    /** Set to `false` to skip the attachment metadata. */
    public AssetsReservationsGetRequest hydrateAttachmentMetadata(Boolean value) { put("hydrate_attachment_metadata", value); return this; }

    /** Set to `true` to include a `record_revision` for checking a later update. */
    public AssetsReservationsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
