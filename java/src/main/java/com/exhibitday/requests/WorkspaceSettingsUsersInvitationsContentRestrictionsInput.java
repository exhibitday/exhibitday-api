// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Team Member or Guest only. An object with any of only_my_events, only_my_travel, only_my_playbook, only_my_activity and only_accessible_related_items, each true or false. Leave a setting out for false. only_my_events, only_my_travel and only_my_playbook also turn on only_my_activity. */
public final class WorkspaceSettingsUsersInvitationsContentRestrictionsInput extends RequestValues {
    public WorkspaceSettingsUsersInvitationsContentRestrictionsInput onlyMyEvents(Boolean value) { put("only_my_events", value); return this; }

    public WorkspaceSettingsUsersInvitationsContentRestrictionsInput onlyMyTravel(Boolean value) { put("only_my_travel", value); return this; }

    public WorkspaceSettingsUsersInvitationsContentRestrictionsInput onlyMyPlaybook(Boolean value) { put("only_my_playbook", value); return this; }

    public WorkspaceSettingsUsersInvitationsContentRestrictionsInput onlyMyActivity(Boolean value) { put("only_my_activity", value); return this; }

    public WorkspaceSettingsUsersInvitationsContentRestrictionsInput onlyAccessibleRelatedItems(Boolean value) { put("only_accessible_related_items", value); return this; }
}
