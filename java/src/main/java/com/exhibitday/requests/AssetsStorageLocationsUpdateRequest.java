// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.storageLocations.update. */
public final class AssetsStorageLocationsUpdateRequest extends RequestValues {
    /** Required. The ID of the Storage Location you want to update. */
    public AssetsStorageLocationsUpdateRequest id(Long value) { put("id", value); return this; }

    public AssetsStorageLocationsUpdateRequest id(long value) { put("id", value); return this; }

    /** The name of the Storage Location. */
    public AssetsStorageLocationsUpdateRequest name(String value) { put("name", value); return this; }

    /** The full street address of the Storage Location. */
    public AssetsStorageLocationsUpdateRequest address(String value) { put("address", value); return this; }

    /** The name of the contact for this location. */
    public AssetsStorageLocationsUpdateRequest pointOfContactName(String value) { put("point_of_contact_name", value); return this; }

    /** The contact phone number for this location. */
    public AssetsStorageLocationsUpdateRequest pointOfContactPhone(String value) { put("point_of_contact_phone", value); return this; }

    /** The contact email text for this location. */
    public AssetsStorageLocationsUpdateRequest pointOfContactEmail(String value) { put("point_of_contact_email", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public AssetsStorageLocationsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsStorageLocationsUpdateRequest clear(String name) { put(name, null); return this; }
}
