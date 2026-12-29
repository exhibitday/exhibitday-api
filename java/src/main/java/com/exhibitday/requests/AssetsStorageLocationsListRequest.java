// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.storageLocations.list. */
public final class AssetsStorageLocationsListRequest extends RequestValues {
    /** Only return this Storage Location. */
    public AssetsStorageLocationsListRequest filterByStorageLocationId(Long value) { put("filter_by_storage_location_id", value); return this; }

    public AssetsStorageLocationsListRequest filterByStorageLocationId(long value) { put("filter_by_storage_location_id", value); return this; }

    /** Order locations by name, ID or creation time. Omit for name ascending. Name ties use ID descending; creation-time ties use ID ascending. Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public AssetsStorageLocationsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of locations to return. */
    public AssetsStorageLocationsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsStorageLocationsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching locations to skip. */
    public AssetsStorageLocationsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsStorageLocationsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsStorageLocationsListRequest clear(String name) { put(name, null); return this; }
}
