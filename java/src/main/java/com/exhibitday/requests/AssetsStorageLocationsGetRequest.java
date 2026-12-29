// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.storageLocations.get. */
public final class AssetsStorageLocationsGetRequest extends RequestValues {
    /** Set to `true` to include a `record_revision` for checking later updates. */
    public AssetsStorageLocationsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
