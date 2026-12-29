// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.get. */
public final class AssetsGetRequest extends RequestValues {
    /** Whether to include the reservations you can read. */
    public AssetsGetRequest hydrateReservations(Boolean value) { put("hydrate_reservations", value); return this; }

    /** Whether to include record_revision for a later change. */
    public AssetsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
