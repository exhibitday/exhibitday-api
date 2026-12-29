// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.models.StorageLocationDetails;
import com.exhibitday.requests.AssetsStorageLocationsCreateRequest;
import com.exhibitday.requests.AssetsStorageLocationsDeleteRequest;
import com.exhibitday.requests.AssetsStorageLocationsGetRequest;
import com.exhibitday.requests.AssetsStorageLocationsListRequest;
import com.exhibitday.requests.AssetsStorageLocationsUpdateRequest;
import java.util.Map;

/** Calls for assets storage locations. */
public final class AssetsStorageLocationsResource {
    private final Transport transport;
    private final AssetsStorageLocationsCapitalAssetsResource capitalAssets;
    private final AssetsStorageLocationsCollateralTransactionsResource collateralTransactions;
    private final AssetsStorageLocationsLogsResource logs;

    AssetsStorageLocationsResource(Transport transport) {
        this.transport = transport;
        this.capitalAssets = new AssetsStorageLocationsCapitalAssetsResource(transport);
        this.collateralTransactions = new AssetsStorageLocationsCollateralTransactionsResource(transport);
        this.logs = new AssetsStorageLocationsLogsResource(transport);
    }

    public AssetsStorageLocationsCapitalAssetsResource capitalAssets() { return capitalAssets; }

    public AssetsStorageLocationsCollateralTransactionsResource collateralTransactions() { return collateralTransactions; }

    public AssetsStorageLocationsLogsResource logs() { return logs; }

    /**
     * Retrieve a Single Storage Location by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-info">API reference</a>
     */
    public StorageLocationDetails get(long id) { return get(id, new AssetsStorageLocationsGetRequest()); }

    /**
     * Retrieve a Single Storage Location by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations-info">API reference</a>
     */
    public StorageLocationDetails get(long id, AssetsStorageLocationsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/storage_locations/info", Call.Retry.SAFE).query(query), Transport.type(StorageLocationDetails.class));
    }

    /**
     * Retrieve Storage Locations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations">API reference</a>
     */
    public Page<StorageLocationDetails> list() { return list(new AssetsStorageLocationsListRequest()); }

    /**
     * Retrieve Storage Locations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations">API reference</a>
     */
    public Page<StorageLocationDetails> list(AssetsStorageLocationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/assets/storage_locations", Call.Retry.SAFE).query(query), Transport.page(StorageLocationDetails.class));
    }

    /**
     * Retrieve Storage Locations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations">API reference</a>
     */
    public Iterable<StorageLocationDetails> listAll() { return listAll(new AssetsStorageLocationsListRequest()); }

    /**
     * Retrieve Storage Locations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#get-v1-assets-storage_locations">API reference</a>
     */
    public Iterable<StorageLocationDetails> listAll(AssetsStorageLocationsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<StorageLocationDetails>>send(new Call("GET", "/v1/assets/storage_locations", Call.Retry.SAFE).query(values), Transport.page(StorageLocationDetails.class)), query, 100);
    }

    /**
     * Add a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#post-v1-assets-storage_locations">API reference</a>
     */
    public StorageLocationDetails create(AssetsStorageLocationsCreateRequest request) { return create(request, null); }

    /**
     * Add a Storage Location. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#post-v1-assets-storage_locations">API reference</a>
     */
    public StorageLocationDetails create(AssetsStorageLocationsCreateRequest request, String idempotencyKey) {
        request.require("name", "address");
        return transport.send(new Call("POST", "/v1/assets/storage_locations", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(StorageLocationDetails.class));
    }

    /**
     * Update a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#patch-v1-assets-storage_locations">API reference</a>
     */
    public StatusResponse update(AssetsStorageLocationsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/assets/storage_locations", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#delete-v1-assets-storage_locations">API reference</a>
     */
    public StatusResponse delete(long id) { return delete(id, new AssetsStorageLocationsDeleteRequest()); }

    /**
     * Delete a Storage Location.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=storage-locations#delete-v1-assets-storage_locations">API reference</a>
     */
    public StatusResponse delete(long id, AssetsStorageLocationsDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/assets/storage_locations", Call.Retry.NOT_SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
