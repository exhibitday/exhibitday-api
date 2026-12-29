// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StorageCollateralTransaction;
import com.exhibitday.requests.AssetsStorageLocationsCollateralTransactionsListRequest;
import java.util.Map;

/** Calls for assets storage locations collateral transactions. */
public final class AssetsStorageLocationsCollateralTransactionsResource {
    private final Transport transport;

    AssetsStorageLocationsCollateralTransactionsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Collateral Transactions at a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions">API reference</a>
     */
    public Page<StorageCollateralTransaction> list(long storageLocationId) { return list(storageLocationId, new AssetsStorageLocationsCollateralTransactionsListRequest()); }

    /**
     * Retrieve Collateral Transactions at a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions">API reference</a>
     */
    public Page<StorageCollateralTransaction> list(long storageLocationId, AssetsStorageLocationsCollateralTransactionsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return transport.send(new Call("GET", "/v1/assets/storage_locations/collateral_transactions", Call.Retry.SAFE).query(query), Transport.page(StorageCollateralTransaction.class));
    }

    /**
     * Retrieve Collateral Transactions at a Storage Location. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions">API reference</a>
     */
    public Iterable<StorageCollateralTransaction> listAll(long storageLocationId) { return listAll(storageLocationId, new AssetsStorageLocationsCollateralTransactionsListRequest()); }

    /**
     * Retrieve Collateral Transactions at a Storage Location. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-collateral_transactions">API reference</a>
     */
    public Iterable<StorageCollateralTransaction> listAll(long storageLocationId, AssetsStorageLocationsCollateralTransactionsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("storage_location_id", storageLocationId);
        return Transport.pages(values -> transport.<Page<StorageCollateralTransaction>>send(new Call("GET", "/v1/assets/storage_locations/collateral_transactions", Call.Retry.SAFE).query(values), Transport.page(StorageCollateralTransaction.class)), query, 100);
    }
}
