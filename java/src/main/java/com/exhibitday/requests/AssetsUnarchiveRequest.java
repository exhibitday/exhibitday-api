// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.unarchive. */
public final class AssetsUnarchiveRequest extends RequestValues {
    /** Required. The ID of the Asset to restore. */
    public AssetsUnarchiveRequest id(Long value) { put("id", value); return this; }

    public AssetsUnarchiveRequest id(long value) { put("id", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public AssetsUnarchiveRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsUnarchiveRequest clear(String name) { put(name, null); return this; }
}
