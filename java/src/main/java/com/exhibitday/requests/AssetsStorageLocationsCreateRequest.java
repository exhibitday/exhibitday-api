// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.storageLocations.create. */
public final class AssetsStorageLocationsCreateRequest extends RequestValues {
    /** Required. The name of the Storage Location. */
    public AssetsStorageLocationsCreateRequest name(String value) { put("name", value); return this; }

    /** Required. The full street address of the Storage Location. */
    public AssetsStorageLocationsCreateRequest address(String value) { put("address", value); return this; }

    /** The name of the contact for this location. */
    public AssetsStorageLocationsCreateRequest pointOfContactName(String value) { put("point_of_contact_name", value); return this; }

    /** The contact phone number for this location. */
    public AssetsStorageLocationsCreateRequest pointOfContactPhone(String value) { put("point_of_contact_phone", value); return this; }

    /** The contact email text for this location. */
    public AssetsStorageLocationsCreateRequest pointOfContactEmail(String value) { put("point_of_contact_email", value); return this; }
}
