// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.requests.AssetsPullSheetExportRequest;
import java.util.Map;

/** Calls for assets pull sheet. */
public final class AssetsPullSheetResource {
    private final Transport transport;

    AssetsPullSheetResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Export an Asset Pull Sheet.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=pull-sheet#get-v1-assets-pull_sheet-export">API reference</a>
     */
    public DownloadedFile export(long eventId) { return export(eventId, new AssetsPullSheetExportRequest()); }

    /**
     * Export an Asset Pull Sheet.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=pull-sheet#get-v1-assets-pull_sheet-export">API reference</a>
     */
    public DownloadedFile export(long eventId, AssetsPullSheetExportRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("event_id", eventId);
        return transport.download(new Call("GET", "/v1/assets/pull_sheet/export", Call.Retry.SAFE).query(query));
    }
}
