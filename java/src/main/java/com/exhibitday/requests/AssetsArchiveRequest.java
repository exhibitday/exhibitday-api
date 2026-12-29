// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.archive. */
public final class AssetsArchiveRequest extends RequestValues {
    /** Required. The ID of the Asset to archive. */
    public AssetsArchiveRequest id(Long value) { put("id", value); return this; }

    public AssetsArchiveRequest id(long value) { put("id", value); return this; }

    /** Whether to remove the Asset’s sharing settings. */
    public AssetsArchiveRequest unshareOnArchive(Boolean value) { put("unshare_on_archive", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public AssetsArchiveRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsArchiveRequest clear(String name) { put(name, null); return this; }
}
