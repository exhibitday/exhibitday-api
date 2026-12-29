// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.User;
import com.exhibitday.models.WorkspaceMember;
import com.exhibitday.models.WorkspaceMemberInfo;
import com.exhibitday.requests.WorkspaceSettingsUsersListRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for workspace settings users. */
public final class WorkspaceSettingsUsersResource {
    private final Transport transport;
    private final WorkspaceSettingsUsersInvolvementsResource involvements;
    private final WorkspaceSettingsUsersLogsResource logs;
    private final WorkspaceSettingsUsersInvitationsResource invitations;

    WorkspaceSettingsUsersResource(Transport transport) {
        this.transport = transport;
        this.involvements = new WorkspaceSettingsUsersInvolvementsResource(transport);
        this.logs = new WorkspaceSettingsUsersLogsResource(transport);
        this.invitations = new WorkspaceSettingsUsersInvitationsResource(transport);
    }

    public WorkspaceSettingsUsersInvolvementsResource involvements() { return involvements; }

    public WorkspaceSettingsUsersLogsResource logs() { return logs; }

    public WorkspaceSettingsUsersInvitationsResource invitations() { return invitations; }

    /**
     * Retrieve a Single Workspace User or Resource by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-info">API reference</a>
     */
    public WorkspaceMemberInfo get(String id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/workspace_settings/users/info", Call.Retry.SAFE).query(query), Transport.type(WorkspaceMemberInfo.class));
    }

    /**
     * Retrieve Workspace Users and Resources.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users">API reference</a>
     */
    public Page<WorkspaceMember> list() { return list(new WorkspaceSettingsUsersListRequest()); }

    /**
     * Retrieve Workspace Users and Resources.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users">API reference</a>
     */
    public Page<WorkspaceMember> list(WorkspaceSettingsUsersListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/workspace_settings/users", Call.Retry.SAFE).query(query), Transport.page(WorkspaceMember.class));
    }

    /**
     * Retrieve Workspace Users and Resources. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users">API reference</a>
     */
    public Iterable<WorkspaceMember> listAll() { return listAll(new WorkspaceSettingsUsersListRequest()); }

    /**
     * Retrieve Workspace Users and Resources. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users">API reference</a>
     */
    public Iterable<WorkspaceMember> listAll(WorkspaceSettingsUsersListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<WorkspaceMember>>send(new Call("GET", "/v1/workspace_settings/users", Call.Retry.SAFE).query(values), Transport.page(WorkspaceMember.class)), query, 100);
    }
}
