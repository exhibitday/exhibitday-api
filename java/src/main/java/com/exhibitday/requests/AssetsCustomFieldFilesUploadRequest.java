// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for assets.customFieldFiles.upload. */
public final class AssetsCustomFieldFilesUploadRequest extends RequestValues {
    /** Required. The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
    public AssetsCustomFieldFilesUploadRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsCustomFieldFilesUploadRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. The custom File field to retrieve or change. */
    public AssetsCustomFieldFilesUploadRequest fieldName(String value) { put("field_name", value); return this; }

    /** Required. The Asset Custom File Attachment to upload. */
    public AssetsCustomFieldFilesUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsCustomFieldFilesUploadRequest clear(String name) { put(name, null); return this; }
}
