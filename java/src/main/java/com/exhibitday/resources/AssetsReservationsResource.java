// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.AssetReservationCancellationOptionsResponse;
import com.exhibitday.models.AssetReservationDetails;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsReservationsCancelRequest;
import com.exhibitday.requests.AssetsReservationsCreateRequest;
import com.exhibitday.requests.AssetsReservationsGetRequest;
import com.exhibitday.requests.AssetsReservationsListRequest;
import com.exhibitday.requests.AssetsReservationsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for assets reservations. */
public final class AssetsReservationsResource {
    private final Transport transport;
    private final AssetsReservationsAttachmentsResource attachments;
    private final AssetsReservationsLogisticalRecordsResource logisticalRecords;

    AssetsReservationsResource(Transport transport) {
        this.transport = transport;
        this.attachments = new AssetsReservationsAttachmentsResource(transport);
        this.logisticalRecords = new AssetsReservationsLogisticalRecordsResource(transport);
    }

    public AssetsReservationsAttachmentsResource attachments() { return attachments; }

    public AssetsReservationsLogisticalRecordsResource logisticalRecords() { return logisticalRecords; }

    /**
     * Retrieve a Single Asset Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-info">API reference</a>
     */
    public AssetReservationDetails get(long assetTypeId, long id) { return get(assetTypeId, id, new AssetsReservationsGetRequest()); }

    /**
     * Retrieve a Single Asset Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-info">API reference</a>
     */
    public AssetReservationDetails get(long assetTypeId, long id, AssetsReservationsGetRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/reservations/info", Call.Retry.SAFE).query(query), Transport.type(AssetReservationDetails.class));
    }

    /**
     * Retrieve Asset Reservations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations">API reference</a>
     */
    public Page<AssetReservationDetails> list(long assetTypeId) { return list(assetTypeId, new AssetsReservationsListRequest()); }

    /**
     * Retrieve Asset Reservations.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations">API reference</a>
     */
    public Page<AssetReservationDetails> list(long assetTypeId, AssetsReservationsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        return transport.send(new Call("GET", "/v1/assets/reservations", Call.Retry.SAFE).query(query), Transport.page(AssetReservationDetails.class));
    }

    /**
     * Retrieve Asset Reservations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations">API reference</a>
     */
    public Iterable<AssetReservationDetails> listAll(long assetTypeId) { return listAll(assetTypeId, new AssetsReservationsListRequest()); }

    /**
     * Retrieve Asset Reservations. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations">API reference</a>
     */
    public Iterable<AssetReservationDetails> listAll(long assetTypeId, AssetsReservationsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        return Transport.pages(values -> transport.<Page<AssetReservationDetails>>send(new Call("GET", "/v1/assets/reservations", Call.Retry.SAFE).query(values), Transport.page(AssetReservationDetails.class)), query, 100);
    }

    /**
     * Add an Asset Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#post-v1-assets-reservations">API reference</a>
     */
    public AssetReservationDetails create(AssetsReservationsCreateRequest request) { return create(request, null); }

    /**
     * Add an Asset Reservation. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#post-v1-assets-reservations">API reference</a>
     */
    public AssetReservationDetails create(AssetsReservationsCreateRequest request, String idempotencyKey) {
        request.require("asset_type_id", "asset_id", "reservation_date");
        return transport.send(new Call("POST", "/v1/assets/reservations", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(AssetReservationDetails.class));
    }

    /**
     * Update an Asset Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#patch-v1-assets-reservations">API reference</a>
     */
    public StatusResponse update(AssetsReservationsUpdateRequest request) {
        request.require("asset_type_id", "id");
        return transport.send(new Call("PATCH", "/v1/assets/reservations", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Retrieve Reservation Cancellation Options.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservation_cancellation_inventory_options">API reference</a>
     */
    public AssetReservationCancellationOptionsResponse cancellationInventoryOptions(long assetTypeId, long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("asset_type_id", assetTypeId);
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/reservation_cancellation_inventory_options", Call.Retry.SAFE).query(query), Transport.type(AssetReservationCancellationOptionsResponse.class));
    }

    /**
     * Cancel an Asset Reservation.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#post-v1-assets-cancel_reservation">API reference</a>
     */
    public StatusResponse cancel(AssetsReservationsCancelRequest request) {
        request.require("asset_type_id", "id");
        return transport.send(new Call("POST", "/v1/assets/cancel_reservation", Call.Retry.NOT_SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }
}
