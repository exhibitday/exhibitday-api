// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.users.invitations.get. */
public final class WorkspaceSettingsUsersInvitationsGetRequest extends RequestValues {
    /** Set to true to include record_revision. Use that value as expected_revision when revoking or re-sending this invitation. */
    public WorkspaceSettingsUsersInvitationsGetRequest includeRecordRevision(Boolean value) { put("$include_record_revision", value); return this; }
}
