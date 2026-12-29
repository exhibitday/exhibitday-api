// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.AssetAvailability;
import com.exhibitday.models.AssetLite;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsArchiveRequest;
import com.exhibitday.requests.AssetsCheckAvailabilityRequest;
import com.exhibitday.requests.AssetsCreateRequest;
import com.exhibitday.requests.AssetsGetRequest;
import com.exhibitday.requests.AssetsListLitesRequest;
import com.exhibitday.requests.AssetsListRequest;
import com.exhibitday.requests.AssetsUnarchiveRequest;
import com.exhibitday.requests.AssetsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for assets. */
public final class AssetsResource {
    private final Transport transport;
    private final AssetsCustomFieldFilesResource customFieldFiles;
    private final AssetsStorageLocationsResource storageLocations;
    private final AssetsInventoryAdjustmentsResource inventoryAdjustments;
    private final AssetsReservationsResource reservations;
    private final AssetsPullSheetResource pullSheet;
    private final AssetsImagesResource images;
    private final AssetsLogsResource logs;

    AssetsResource(Transport transport) {
        this.transport = transport;
        this.customFieldFiles = new AssetsCustomFieldFilesResource(transport);
        this.storageLocations = new AssetsStorageLocationsResource(transport);
        this.inventoryAdjustments = new AssetsInventoryAdjustmentsResource(transport);
        this.reservations = new AssetsReservationsResource(transport);
        this.pullSheet = new AssetsPullSheetResource(transport);
        this.images = new AssetsImagesResource(transport);
        this.logs = new AssetsLogsResource(transport);
    }

    public AssetsCustomFieldFilesResource customFieldFiles() { return customFieldFiles; }

    public AssetsStorageLocationsResource storageLocations() { return storageLocations; }

    public AssetsInventoryAdjustmentsResource inventoryAdjustments() { return inventoryAdjustments; }

    public AssetsReservationsResource reservations() { return reservations; }

    public AssetsPullSheetResource pullSheet() { return pullSheet; }

    public AssetsImagesResource images() { return images; }

    public AssetsLogsResource logs() { return logs; }

    /**
     * Retrieve a Single Asset by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-info">API reference</a>
     */
    public Asset get(long id) { return get(id, new AssetsGetRequest()); }

    /**
     * Retrieve a Single Asset by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets-info">API reference</a>
     */
    public Asset get(long id, AssetsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/info", Call.Retry.SAFE).query(query), Transport.type(Asset.class));
    }

    /**
     * Retrieve Assets.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Page<Asset> list() { return list(new AssetsListRequest()); }

    /**
     * Retrieve Assets.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Page<Asset> list(AssetsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/assets", Call.Retry.SAFE).query(query), Transport.page(Asset.class));
    }

    /**
     * Retrieve Assets. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Iterable<Asset> listAll() { return listAll(new AssetsListRequest()); }

    /**
     * Retrieve Assets. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Iterable<Asset> listAll(AssetsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<Asset>>send(new Call("GET", "/v1/assets", Call.Retry.SAFE).query(values), Transport.page(Asset.class)), query, 100);
    }

    /**
     * Retrieve Assets (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Page<AssetLite> listLites() { return listLites(new AssetsListLitesRequest()); }

    /**
     * Retrieve Assets (shorter records).
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Page<AssetLite> listLites(AssetsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_asset_lites", true);
        return transport.send(new Call("GET", "/v1/assets", Call.Retry.SAFE).query(query), Transport.page(AssetLite.class));
    }

    /**
     * Retrieve Assets (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Iterable<AssetLite> listAllLites() { return listAllLites(new AssetsListLitesRequest()); }

    /**
     * Retrieve Assets (shorter records). Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#get-v1-assets">API reference</a>
     */
    public Iterable<AssetLite> listAllLites(AssetsListLitesRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("$return_asset_lites", true);
        return Transport.pages(values -> transport.<Page<AssetLite>>send(new Call("GET", "/v1/assets", Call.Retry.SAFE).query(values), Transport.page(AssetLite.class)), query, 100);
    }

    /**
     * Add an Asset.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets">API reference</a>
     */
    public Asset create(AssetsCreateRequest request) { return create(request, null); }

    /**
     * Add an Asset. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets">API reference</a>
     */
    public Asset create(AssetsCreateRequest request, String idempotencyKey) {
        request.require("asset_type_id");
        return transport.send(new Call("POST", "/v1/assets", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(Asset.class));
    }

    /**
     * Update an Asset.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#patch-v1-assets">API reference</a>
     */
    public StatusResponse update(AssetsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/assets", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Asset.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#delete-v1-assets">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/assets", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Archive an Asset.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-archive">API reference</a>
     */
    public StatusResponse archive(AssetsArchiveRequest request) {
        request.require("id");
        return transport.send(new Call("POST", "/v1/assets/archive", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Restore an Archived Asset.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5#post-v1-assets-unarchive">API reference</a>
     */
    public StatusResponse unarchive(AssetsUnarchiveRequest request) {
        request.require("id");
        return transport.send(new Call("POST", "/v1/assets/unarchive", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Retrieve Asset Reservation Availability.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=availability#get-v1-assets-availability">API reference</a>
     */
    public AssetAvailability checkAvailability(long assetId, long assetTypeId) { return checkAvailability(assetId, assetTypeId, new AssetsCheckAvailabilityRequest()); }

    /**
     * Retrieve Asset Reservation Availability.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=availability#get-v1-assets-availability">API reference</a>
     */
    public AssetAvailability checkAvailability(long assetId, long assetTypeId, AssetsCheckAvailabilityRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_id", assetId);
        query.put("asset_type_id", assetTypeId);
        return transport.send(new Call("GET", "/v1/assets/availability", Call.Retry.SAFE).query(query), Transport.type(AssetAvailability.class));
    }
}
