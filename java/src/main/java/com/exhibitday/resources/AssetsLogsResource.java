// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.AssetsLogsListRequest;
import java.util.Map;

/** Calls for assets logs. */
public final class AssetsLogsResource {
    private final Transport transport;

    AssetsLogsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve an Asset's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logs#get-v1-assets-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long assetId) { return list(assetId, new AssetsLogsListRequest()); }

    /**
     * Retrieve an Asset's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logs#get-v1-assets-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long assetId, AssetsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_id", assetId);
        return transport.send(new Call("GET", "/v1/assets/logs", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve an Asset's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logs#get-v1-assets-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long assetId) { return listAll(assetId, new AssetsLogsListRequest()); }

    /**
     * Retrieve an Asset's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logs#get-v1-assets-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long assetId, AssetsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_id", assetId);
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/assets/logs", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
