// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.AssetLite;
import com.exhibitday.requests.AssetsStorageLocationsCapitalAssetsListLitesRequest;
import com.exhibitday.requests.AssetsStorageLocationsCapitalAssetsListRequest;
import java.util.Map;

/** Calls for assets storage locations capital assets. */
public final class AssetsStorageLocationsCapitalAssetsResource {
    private final Transport transport;

    AssetsStorageLocationsCapitalAssetsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Capital Assets at a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Page<Asset> list(long storageLocationId) { return list(storageLocationId, new AssetsStorageLocationsCapitalAssetsListRequest()); }

    /**
     * Retrieve Capital Assets at a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Page<Asset> list(long storageLocationId, AssetsStorageLocationsCapitalAssetsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return transport.send(new Call("GET", "/v1/assets/storage_locations/capital_assets", Call.Retry.SAFE).query(query), Transport.page(Asset.class));
    }

    /**
     * Retrieve Capital Assets at a Storage Location. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Iterable<Asset> listAll(long storageLocationId) { return listAll(storageLocationId, new AssetsStorageLocationsCapitalAssetsListRequest()); }

    /**
     * Retrieve Capital Assets at a Storage Location. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Iterable<Asset> listAll(long storageLocationId, AssetsStorageLocationsCapitalAssetsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return Transport.pages(values -> transport.<Page<Asset>>send(new Call("GET", "/v1/assets/storage_locations/capital_assets", Call.Retry.SAFE).query(values), Transport.page(Asset.class)), query, 100);
    }

    /**
     * Retrieve Capital Assets at a Storage Location (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Page<AssetLite> listLites(long storageLocationId) { return listLites(storageLocationId, new AssetsStorageLocationsCapitalAssetsListLitesRequest()); }

    /**
     * Retrieve Capital Assets at a Storage Location (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Page<AssetLite> listLites(long storageLocationId, AssetsStorageLocationsCapitalAssetsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        query.put("$return_asset_lites", true);
        return transport.send(new Call("GET", "/v1/assets/storage_locations/capital_assets", Call.Retry.SAFE).query(query), Transport.page(AssetLite.class));
    }

    /**
     * Retrieve Capital Assets at a Storage Location (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Iterable<AssetLite> listAllLites(long storageLocationId) { return listAllLites(storageLocationId, new AssetsStorageLocationsCapitalAssetsListLitesRequest()); }

    /**
     * Retrieve Capital Assets at a Storage Location (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-capital_assets">API reference</a>
     */
    public Iterable<AssetLite> listAllLites(long storageLocationId, AssetsStorageLocationsCapitalAssetsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        query.put("$return_asset_lites", true);
        return Transport.pages(values -> transport.<Page<AssetLite>>send(new Call("GET", "/v1/assets/storage_locations/capital_assets", Call.Retry.SAFE).query(values), Transport.page(AssetLite.class)), query, 100);
    }
}
