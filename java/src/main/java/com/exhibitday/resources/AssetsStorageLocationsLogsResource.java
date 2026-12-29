// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.WorkspaceLog;
import com.exhibitday.requests.AssetsStorageLocationsLogsListRequest;
import java.util.Map;

/** Calls for assets storage locations logs. */
public final class AssetsStorageLocationsLogsResource {
    private final Transport transport;

    AssetsStorageLocationsLogsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Storage Location's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long storageLocationId) { return list(storageLocationId, new AssetsStorageLocationsLogsListRequest()); }

    /**
     * Retrieve a Storage Location's Logs.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-logs">API reference</a>
     */
    public Page<WorkspaceLog> list(long storageLocationId, AssetsStorageLocationsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return transport.send(new Call("GET", "/v1/assets/storage_locations/logs", Call.Retry.SAFE).query(query), Transport.page(WorkspaceLog.class));
    }

    /**
     * Retrieve a Storage Location's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long storageLocationId) { return listAll(storageLocationId, new AssetsStorageLocationsLogsListRequest()); }

    /**
     * Retrieve a Storage Location's Logs. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-logs">API reference</a>
     */
    public Iterable<WorkspaceLog> listAll(long storageLocationId, AssetsStorageLocationsLogsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return Transport.pages(values -> transport.<Page<WorkspaceLog>>send(new Call("GET", "/v1/assets/storage_locations/logs", Call.Retry.SAFE).query(values), Transport.page(WorkspaceLog.class)), query, 100);
    }
}
