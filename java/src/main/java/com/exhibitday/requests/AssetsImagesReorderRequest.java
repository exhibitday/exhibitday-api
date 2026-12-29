// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for assets.images.reorder. */
public final class AssetsImagesReorderRequest extends RequestValues {
    /** Required. The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
    public AssetsImagesReorderRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsImagesReorderRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. Every current image filename, once each, in the desired order. */
    public AssetsImagesReorderRequest imageFilenames(List<String> value) { put("image_filenames", value); return this; }

    /** The record_revision returned by GET /v1/assets/images with $include_record_revision=true. Include it to avoid overwriting changes to its image gallery. Omit it to skip this check. */
    public AssetsImagesReorderRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsImagesReorderRequest clear(String name) { put(name, null); return this; }
}
