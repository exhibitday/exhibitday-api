// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Part of a request. */
public final class AssetsReservationsOptionalAccessoriesInputItem extends RequestValues {
    /** Required.  */
    public AssetsReservationsOptionalAccessoriesInputItem optionalAccessoryId(Long value) { put("optional_accessory_id", value); return this; }

    public AssetsReservationsOptionalAccessoriesInputItem optionalAccessoryId(long value) { put("optional_accessory_id", value); return this; }

    /** Required.  */
    public AssetsReservationsOptionalAccessoriesInputItem quantity(Long value) { put("quantity", value); return this; }

    public AssetsReservationsOptionalAccessoriesInputItem quantity(long value) { put("quantity", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsOptionalAccessoriesInputItem clear(String name) { put(name, null); return this; }
}
