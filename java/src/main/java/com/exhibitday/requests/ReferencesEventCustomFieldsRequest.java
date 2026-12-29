// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for references.eventCustomFields. */
public final class ReferencesEventCustomFieldsRequest extends RequestValues {
    /** Set true to also include custom File fields and their field_name values. Omit this option or use false for the existing list. The option returns definitions only, without saved field values, attachment ids or file contents. Matching copies count once. Cookie-only options are refused. */
    public ReferencesEventCustomFieldsRequest hydrateFileFields(Boolean value) { put("hydrate_file_fields", value); return this; }

    /** Set to false to omit hidden custom fields. */
    public ReferencesEventCustomFieldsRequest includeHiddenFields(Boolean value) { put("include_hidden_fields", value); return this; }
}
