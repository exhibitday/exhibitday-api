// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.User;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.WorkspaceSettingsUsersLogsListRequest;
import java.util.Map;

/** Calls for workspace settings users logs. */
public final class WorkspaceSettingsUsersLogsResource {
    private final Transport transport;

    WorkspaceSettingsUsersLogsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a User's Workspace Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(String userId) { return list(userId, new WorkspaceSettingsUsersLogsListRequest()); }

    /**
     * Retrieve a User's Workspace Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(String userId, WorkspaceSettingsUsersLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("user_id", userId);
        return transport.send(new Call("GET", "/v1/workspace_settings/users/logs", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve a User's Workspace Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(String userId) { return listAll(userId, new WorkspaceSettingsUsersLogsListRequest()); }

    /**
     * Retrieve a User's Workspace Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=users#get-v1-workspace_settings-users-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(String userId, WorkspaceSettingsUsersLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("user_id", userId);
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/workspace_settings/users/logs", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
