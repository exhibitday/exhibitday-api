// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.users.invitations.delete. */
public final class WorkspaceSettingsUsersInvitationsDeleteRequest extends RequestValues {
    /** The record_revision from this invitation's Info response. Include it to revoke only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check. */
    public WorkspaceSettingsUsersInvitationsDeleteRequest expectedRevision(String value) { put("expected_revision", value); return this; }
}
