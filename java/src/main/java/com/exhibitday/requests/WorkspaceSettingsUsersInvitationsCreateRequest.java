// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for workspaceSettings.users.invitations.create. */
public final class WorkspaceSettingsUsersInvitationsCreateRequest extends RequestValues {
    /** Required. The email address of the person to invite. */
    public WorkspaceSettingsUsersInvitationsCreateRequest email(String value) { put("email", value); return this; }

    /** Required. Choose the intended workspace role. This choice is required. */
    public WorkspaceSettingsUsersInvitationsCreateRequest workspaceRoleId(Long value) { put("workspace_role_id", value); return this; }

    public WorkspaceSettingsUsersInvitationsCreateRequest workspaceRoleId(long value) { put("workspace_role_id", value); return this; }

    /** Whether to email the invitation right away and send the automatic reminder. Default: true. Set it to false to save the invitation without those emails. You can still send it whenever you choose with Resend, through the API or in the web app; that sends the email without changing this preference. */
    public WorkspaceSettingsUsersInvitationsCreateRequest sendInvitationEmail(Boolean value) { put("send_invitation_email", value); return this; }

    /** Team Member or Guest only. A JSON array of the permission IDs to deny. Get the IDs, each role's defaults and the rules from GET /v1/references/permissions_and_content_restrictions. Omit it to use the role's defaults. [] denies nothing the role can choose */
    public WorkspaceSettingsUsersInvitationsCreateRequest permissionDenialIds(List<Long> value) { put("permission_denial_ids", value); return this; }

    /** Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity. */
    public WorkspaceSettingsUsersInvitationsCreateRequest contentRestrictions(WorkspaceSettingsUsersInvitationsContentRestrictionsInput value) { put("content_restrictions", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUsersInvitationsCreateRequest clear(String name) { put(name, null); return this; }
}
