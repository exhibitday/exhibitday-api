// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.WorkspaceSettings;
import com.exhibitday.requests.WorkspaceSettingsGetRequest;
import com.exhibitday.requests.WorkspaceSettingsUpdateRequest;
import java.util.Map;

/** Calls for workspace settings. */
public final class WorkspaceSettingsResource {
    private final Transport transport;
    private final WorkspaceSettingsUsersResource users;
    private final WorkspaceSettingsLogsResource logs;

    WorkspaceSettingsResource(Transport transport) {
        this.transport = transport;
        this.users = new WorkspaceSettingsUsersResource(transport);
        this.logs = new WorkspaceSettingsLogsResource(transport);
    }

    public WorkspaceSettingsUsersResource users() { return users; }

    public WorkspaceSettingsLogsResource logs() { return logs; }

    /**
     * Retrieve Workspace Settings.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6#get-v1-workspace_settings">API reference</a>
     */
    public WorkspaceSettings get() { return get(new WorkspaceSettingsGetRequest()); }

    /**
     * Retrieve Workspace Settings.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6#get-v1-workspace_settings">API reference</a>
     */
    public WorkspaceSettings get(WorkspaceSettingsGetRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/workspace_settings", Call.Retry.SAFE).query(query), Transport.type(WorkspaceSettings.class));
    }

    /**
     * Update Workspace Settings.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6#patch-v1-workspace_settings">API reference</a>
     */
    public StatusResponse update() { return update(new WorkspaceSettingsUpdateRequest()); }

    /**
     * Update Workspace Settings.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6#patch-v1-workspace_settings">API reference</a>
     */
    public StatusResponse update(WorkspaceSettingsUpdateRequest request) {
        return transport.send(new Call("PATCH", "/v1/workspace_settings", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }
}
