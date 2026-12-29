// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.WorkspaceSettingsLogsListRequest;
import java.util.Map;

/** Calls for workspace settings logs. */
public final class WorkspaceSettingsLogsResource {
    private final Transport transport;

    WorkspaceSettingsLogsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Workspace Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=logs#get-v1-workspace_settings-logs">API reference</a>
     */
    public Page<WorkspaceLog> list() { return list(new WorkspaceSettingsLogsListRequest()); }

    /**
     * Retrieve Workspace Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=logs#get-v1-workspace_settings-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(WorkspaceSettingsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/workspace_settings/logs", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve Workspace Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=logs#get-v1-workspace_settings-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll() { return listAll(new WorkspaceSettingsLogsListRequest()); }

    /**
     * Retrieve Workspace Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=6&amp;topic=logs#get-v1-workspace_settings-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(WorkspaceSettingsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/workspace_settings/logs", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
