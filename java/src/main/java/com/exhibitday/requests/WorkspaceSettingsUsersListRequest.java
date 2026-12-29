// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for workspaceSettings.users.list. */
public final class WorkspaceSettingsUsersListRequest extends RequestValues {
    /** Only return the matching active users or Resources. Send one ID or an array of IDs from this workspace's Users list. Omit or send [] for no ID filter. Each ID allows up to 128 characters. IDs are case-sensitive text, not numbers. No matches returns an empty list. */
    public WorkspaceSettingsUsersListRequest filterByUserIds(List<String> value) { put("filter_by_user_ids", value); return this; }

    /** Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched. */
    public WorkspaceSettingsUsersListRequest filterByNameContainsText(String value) { put("filter_by_name_contains_text", value); return this; }

    /** Only include the user or Resource with this email address (a Resource's recorded contact email). The whole address must match; letter case, accents and surrounding spaces are ignored. */
    public WorkspaceSettingsUsersListRequest filterByEmail(String value) { put("filter_by_email", value); return this; }

    /** Only include members with this workspace role: 1 (Admin), 2 (Team Member), 3 (Guest) or 4 (Resource). Leave it out for every role. */
    public WorkspaceSettingsUsersListRequest filterByWorkspaceRoleId(Long value) { put("filter_by_workspace_role_id", value); return this; }

    public WorkspaceSettingsUsersListRequest filterByWorkspaceRoleId(long value) { put("filter_by_workspace_role_id", value); return this; }

    /** Pass true to return only Resources, or false to return only users who can sign in. Leave it out to include both. */
    public WorkspaceSettingsUsersListRequest filterByIsResource(Boolean value) { put("filter_by_is_resource", value); return this; }

    /** Pass true to include each user's current effective permissions and all five content restrictions. The default is false, which leaves permissions=null for users. Resources always have permissions=null. */
    public WorkspaceSettingsUsersListRequest hydratePermissions(Boolean value) { put("hydrate_permissions", value); return this; }

    /** The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
    public WorkspaceSettingsUsersListRequest limit(Long value) { put("$limit", value); return this; }

    public WorkspaceSettingsUsersListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
    public WorkspaceSettingsUsersListRequest offset(Long value) { put("$offset", value); return this; }

    public WorkspaceSettingsUsersListRequest offset(long value) { put("$offset", value); return this; }

    /** Order workspace members by their opaque user IDs (the default, ascending; membership ID breaks ties), or by display name as ExhibitDay shows it in your workspace's name format, such as `Jane Smith` or `Smith, Jane` (user ID breaks ties). Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public WorkspaceSettingsUsersListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUsersListRequest clear(String name) { put(name, null); return this; }
}
