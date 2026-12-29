// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.storageLocations.delete. */
public final class AssetsStorageLocationsDeleteRequest extends RequestValues {
    /** The ID of the Storage Location that will receive the Assets and inventory records. It must be a different location in your workspace. */
    public AssetsStorageLocationsDeleteRequest transferToStorageLocationId(Long value) { put("transfer_to_storage_location_id", value); return this; }

    public AssetsStorageLocationsDeleteRequest transferToStorageLocationId(long value) { put("transfer_to_storage_location_id", value); return this; }

    /** The name of the Storage Location you want to create. */
    public AssetsStorageLocationsDeleteRequest newStorageLocationName(String value) { put("new_storage_location_name", value); return this; }

    /** The full street address of the new Storage Location. */
    public AssetsStorageLocationsDeleteRequest newStorageLocationAddress(String value) { put("new_storage_location_address", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsStorageLocationsDeleteRequest clear(String name) { put(name, null); return this; }
}
