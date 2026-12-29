// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for assets.images.upload. */
public final class AssetsImagesUploadRequest extends RequestValues {
    /** Required. The ID of the Asset whose images to use, from Retrieve Assets (GET /v1/assets) or its create response. */
    public AssetsImagesUploadRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsImagesUploadRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. One PNG, JPEG or GIF image. */
    public AssetsImagesUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** An optional crop rectangle in the uploaded image's raw pixels. */
    public AssetsImagesUploadRequest crop(String value) { put("crop", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsImagesUploadRequest clear(String name) { put(name, null); return this; }
}
