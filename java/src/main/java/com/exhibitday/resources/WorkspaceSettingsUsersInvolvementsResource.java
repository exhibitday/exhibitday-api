// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Event;
import com.exhibitday.models.User;
import com.exhibitday.models.WorkspaceMemberInvolvement;
import com.exhibitday.requests.WorkspaceSettingsUsersInvolvementsListRequest;
import java.util.Map;

/** Calls for workspace settings users involvements. */
public final class WorkspaceSettingsUsersInvolvementsResource {
    private final Transport transport;

    WorkspaceSettingsUsersInvolvementsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a User's Event Involvements.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-involvements">API reference</a>
     */
    public Page<WorkspaceMemberInvolvement> list(String userId) { return list(userId, new WorkspaceSettingsUsersInvolvementsListRequest()); }

    /**
     * Retrieve a User's Event Involvements.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-involvements">API reference</a>
     */
    public Page<WorkspaceMemberInvolvement> list(String userId, WorkspaceSettingsUsersInvolvementsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("user_id", userId);
        return transport.send(new Call("GET", "/v1/workspace_settings/users/involvements", Call.Retry.SAFE).query(query), Transport.page(WorkspaceMemberInvolvement.class));
    }

    /**
     * Retrieve a User's Event Involvements. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-involvements">API reference</a>
     */
    public Iterable<WorkspaceMemberInvolvement> listAll(String userId) { return listAll(userId, new WorkspaceSettingsUsersInvolvementsListRequest()); }

    /**
     * Retrieve a User's Event Involvements. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-involvements">API reference</a>
     */
    public Iterable<WorkspaceMemberInvolvement> listAll(String userId, WorkspaceSettingsUsersInvolvementsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("user_id", userId);
        return Transport.pages(values -> transport.<Page<WorkspaceMemberInvolvement>>send(new Call("GET", "/v1/workspace_settings/users/involvements", Call.Retry.SAFE).query(values), Transport.page(WorkspaceMemberInvolvement.class)), query, 100);
    }
}
