// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.users.invitations.list. */
public final class WorkspaceSettingsUsersInvitationsListRequest extends RequestValues {
    /** Select one open status. Leave it out for both. Accepted means the person accepted the invitation but has not yet joined. */
    public WorkspaceSettingsUsersInvitationsListRequest filterByStatus(String value) { put("filter_by_status", value); return this; }

    /** Only include invitations sent to this email address, for example to check whether someone already has an open invitation before you invite them. The whole address must match; letter case, accents and surrounding spaces are ignored. */
    public WorkspaceSettingsUsersInvitationsListRequest filterByEmail(String value) { put("filter_by_email", value); return this; }

    /** The most invitations to return, as a positive whole number. Omit it for all remaining matching invitations. */
    public WorkspaceSettingsUsersInvitationsListRequest limit(Long value) { put("$limit", value); return this; }

    public WorkspaceSettingsUsersInvitationsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching invitations to skip: 0 or more. The default is 0. */
    public WorkspaceSettingsUsersInvitationsListRequest offset(Long value) { put("$offset", value); return this; }

    public WorkspaceSettingsUsersInvitationsListRequest offset(long value) { put("$offset", value); return this; }

    /** Order invitations by their IDs. Omit for oldest first; request descending order for newest first. Unsupported choices are refused. */
    public WorkspaceSettingsUsersInvitationsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUsersInvitationsListRequest clear(String name) { put(name, null); return this; }
}
