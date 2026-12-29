// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for references.assetCustomFields. */
public final class ReferencesAssetCustomFieldsRequest extends RequestValues {
    /** Set to false to omit hidden custom fields. */
    public ReferencesAssetCustomFieldsRequest includeHiddenFields(Boolean value) { put("include_hidden_fields", value); return this; }
}
