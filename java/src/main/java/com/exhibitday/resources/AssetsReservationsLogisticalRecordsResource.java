// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.AssetReservationLogisticalRecord;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsReservationsLogisticalRecordsCreateRequest;
import com.exhibitday.requests.AssetsReservationsLogisticalRecordsDeleteRequest;
import com.exhibitday.requests.AssetsReservationsLogisticalRecordsListRequest;
import com.exhibitday.requests.AssetsReservationsLogisticalRecordsUpdateRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for assets reservations logistical records. */
public final class AssetsReservationsLogisticalRecordsResource {
    private final Transport transport;

    AssetsReservationsLogisticalRecordsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve a Single Reservation Logistical Record by ID.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#get-v1-assets-reservation_logistical_records-info">API reference</a>
     */
    public AssetReservationLogisticalRecord get(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("GET", "/v1/assets/reservation_logistical_records/info", Call.Retry.SAFE).query(query), Transport.type(AssetReservationLogisticalRecord.class));
    }

    /**
     * Retrieve Reservation Logistical Records.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#get-v1-assets-reservation_logistical_records">API reference</a>
     */
    public Page<AssetReservationLogisticalRecord> list(long assetTypeId, long reservationId) { return list(assetTypeId, reservationId, new AssetsReservationsLogisticalRecordsListRequest()); }

    /**
     * Retrieve Reservation Logistical Records.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#get-v1-assets-reservation_logistical_records">API reference</a>
     */
    public Page<AssetReservationLogisticalRecord> list(long assetTypeId, long reservationId, AssetsReservationsLogisticalRecordsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        query.put("reservation_id", reservationId);
        return transport.send(new Call("GET", "/v1/assets/reservation_logistical_records", Call.Retry.SAFE).query(query), Transport.page(AssetReservationLogisticalRecord.class));
    }

    /**
     * Retrieve Reservation Logistical Records. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#get-v1-assets-reservation_logistical_records">API reference</a>
     */
    public Iterable<AssetReservationLogisticalRecord> listAll(long assetTypeId, long reservationId) { return listAll(assetTypeId, reservationId, new AssetsReservationsLogisticalRecordsListRequest()); }

    /**
     * Retrieve Reservation Logistical Records. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#get-v1-assets-reservation_logistical_records">API reference</a>
     */
    public Iterable<AssetReservationLogisticalRecord> listAll(long assetTypeId, long reservationId, AssetsReservationsLogisticalRecordsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        query.put("reservation_id", reservationId);
        return Transport.pages(values -> transport.<Page<AssetReservationLogisticalRecord>>send(new Call("GET", "/v1/assets/reservation_logistical_records", Call.Retry.SAFE).query(values), Transport.page(AssetReservationLogisticalRecord.class)), query, 100);
    }

    /**
     * Add a Reservation Logistical Record.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#post-v1-assets-reservation_logistical_records">API reference</a>
     */
    public AssetReservationLogisticalRecord create(AssetsReservationsLogisticalRecordsCreateRequest request) { return create(request, null); }

    /**
     * Add a Reservation Logistical Record. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#post-v1-assets-reservation_logistical_records">API reference</a>
     */
    public AssetReservationLogisticalRecord create(AssetsReservationsLogisticalRecordsCreateRequest request, String idempotencyKey) {
        request.require("asset_type_id", "reservation_id", "record_type_id", "record_date");
        return transport.send(new Call("POST", "/v1/assets/reservation_logistical_records", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).body(request.asMap()).idempotencyKey(idempotencyKey), Transport.type(AssetReservationLogisticalRecord.class));
    }

    /**
     * Update a Reservation Logistical Record.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#patch-v1-assets-reservation_logistical_records">API reference</a>
     */
    public StatusResponse update(AssetsReservationsLogisticalRecordsUpdateRequest request) {
        request.require("id");
        return transport.send(new Call("PATCH", "/v1/assets/reservation_logistical_records", Call.Retry.SAFE).body(request.asMap()), Transport.type(StatusResponse.class));
    }

    /**
     * Delete a Reservation Logistical Record.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#delete-v1-assets-reservation_logistical_records">API reference</a>
     */
    public StatusResponse delete(long id) { return delete(id, new AssetsReservationsLogisticalRecordsDeleteRequest()); }

    /**
     * Delete a Reservation Logistical Record.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=logistical-records#delete-v1-assets-reservation_logistical_records">API reference</a>
     */
    public StatusResponse delete(long id, AssetsReservationsLogisticalRecordsDeleteRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/assets/reservation_logistical_records", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }
}
