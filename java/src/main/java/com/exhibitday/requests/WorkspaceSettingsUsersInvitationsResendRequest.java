// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.users.invitations.resend. */
public final class WorkspaceSettingsUsersInvitationsResendRequest extends RequestValues {
    /** Required. The invitation ID from the open invitation list, Info response or creation receipt. */
    public WorkspaceSettingsUsersInvitationsResendRequest id(Long value) { put("id", value); return this; }

    public WorkspaceSettingsUsersInvitationsResendRequest id(long value) { put("id", value); return this; }

    /** The record_revision from this invitation's Info response. Include it to re-send the invitation only if its recipient, intended access, status and notification preference still match that read. Omit it to skip this check. */
    public WorkspaceSettingsUsersInvitationsResendRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUsersInvitationsResendRequest clear(String name) { put(name, null); return this; }
}
