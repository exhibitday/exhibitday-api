// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.images.delete. */
public final class AssetsImagesDeleteRequest extends RequestValues {
    /** The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check. */
    public AssetsImagesDeleteRequest expectedRevision(String value) { put("expected_revision", value); return this; }
}
