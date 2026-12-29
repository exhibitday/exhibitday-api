// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.get. */
public final class WorkspaceSettingsGetRequest extends RequestValues {
    /** Include the available currency, time-zone and fiscal-year start-month choices. The default is false; available_options is null unless requested. */
    public WorkspaceSettingsGetRequest includeAvailableOptions(Boolean value) { put("include_available_options", value); return this; }

    /** Set to true to include record_revision in the response. Send that value as expected_revision when updating to check for conflicting changes. */
    public WorkspaceSettingsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
