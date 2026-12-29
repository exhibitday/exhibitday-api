// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for assets.customFieldFiles.replace. */
public final class AssetsCustomFieldFilesReplaceRequest extends RequestValues {
    /** Required. The ID of the Asset, from Retrieve Assets (GET /v1/assets) or its create response. */
    public AssetsCustomFieldFilesReplaceRequest assetId(Long value) { put("asset_id", value); return this; }

    public AssetsCustomFieldFilesReplaceRequest assetId(long value) { put("asset_id", value); return this; }

    /** Required. The custom File field to retrieve or change. */
    public AssetsCustomFieldFilesReplaceRequest fieldName(String value) { put("field_name", value); return this; }

    /** Required. The Asset Custom File Attachment to upload. */
    public AssetsCustomFieldFilesReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsCustomFieldFilesReplaceRequest clear(String name) { put(name, null); return this; }
}
