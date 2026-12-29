// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.InventoryAdjustmentDetails;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsInventoryAdjustmentsCreateRequest;
import com.exhibitday.requests.AssetsInventoryAdjustmentsDeleteRequest;
import com.exhibitday.requests.AssetsInventoryAdjustmentsGetRequest;
import com.exhibitday.requests.AssetsInventoryAdjustmentsListRequest;
import com.exhibitday.requests.AssetsInventoryAdjustmentsUpdateRequest;
import java.util.Map;

/** Calls for assets inventory adjustments. */
public final class AssetsInventoryAdjustmentsResource {
    private final Transport transport;

    AssetsInventoryAdjustmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Inventory Adjustment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments-info">API reference</a>
     */
    public InventoryAdjustmentDetails get(long id) { return get(id, new AssetsInventoryAdjustmentsGetRequest()); }

    /**
     * Retrieve a Single Inventory Adjustment by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments-info">API reference</a>
     */
    public InventoryAdjustmentDetails get(long id, AssetsInventoryAdjustmentsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/inventory_adjustments/info", Call.Retry.SAFE).query(query), Transport.type(InventoryAdjustmentDetails.class));
    }

    /**
     * Retrieve Inventory Adjustments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments">API reference</a>
     */
    public Page<InventoryAdjustmentDetails> list() { return list(new AssetsInventoryAdjustmentsListRequest()); }

    /**
     * Retrieve Inventory Adjustments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments">API reference</a>
     */
    public Page<InventoryAdjustmentDetails> list(AssetsInventoryAdjustmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return transport.send(new Call("GET", "/v1/assets/inventory_adjustments", Call.Retry.SAFE).query(query), Transport.page(InventoryAdjustmentDetails.class));
    }

    /**
     * Retrieve Inventory Adjustments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments">API reference</a>
     */
    public Iterable<InventoryAdjustmentDetails> listAll() { return listAll(new AssetsInventoryAdjustmentsListRequest()); }

    /**
     * Retrieve Inventory Adjustments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#get-v1-assets-inventory_adjustments">API reference</a>
     */
    public Iterable<InventoryAdjustmentDetails> listAll(AssetsInventoryAdjustmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        return Transport.pages(values -> transport.<Page<InventoryAdjustmentDetails>>send(new Call("GET", "/v1/assets/inventory_adjustments", Call.Retry.SAFE).query(values), Transport.page(InventoryAdjustmentDetails.class)), query, 100);
    }

    /**
     * Add an Inventory Adjustment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#post-v1-assets-inventory_adjustments">API reference</a>
     */
    public InventoryAdjustmentDetails create(AssetsInventoryAdjustmentsCreateRequest request) { return create(request, null); }

    /**
     * Add an Inventory Adjustment. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#post-v1-assets-inventory_adjustments">API reference</a>
     */
    public InventoryAdjustmentDetails create(AssetsInventoryAdjustmentsCreateRequest request, String idempotencyKey) {
        request.require("asset_id", "quantity", "is_increase", "description");
        return transport.send(new Call("POST", "/v1/assets/inventory_adjustments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(InventoryAdjustmentDetails.class));
    }

    /**
     * Update an Inventory Adjustment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#patch-v1-assets-inventory_adjustments">API reference</a>
     */
    public StatusResponse update(AssetsInventoryAdjustmentsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/assets/inventory_adjustments", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete an Inventory Adjustment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#delete-v1-assets-inventory_adjustments">API reference</a>
     */
    public StatusResponse delete(long id) { return delete(id, new AssetsInventoryAdjustmentsDeleteRequest()); }

    /**
     * Delete an Inventory Adjustment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=inventory-adjustments#delete-v1-assets-inventory_adjustments">API reference</a>
     */
    public StatusResponse delete(long id, AssetsInventoryAdjustmentsDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/assets/inventory_adjustments", Call.Retry.NOT_SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
