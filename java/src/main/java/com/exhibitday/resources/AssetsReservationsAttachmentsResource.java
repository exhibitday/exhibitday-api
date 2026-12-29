// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Call;
import com.exhibitday.DownloadedFile;
import com.exhibitday.Page;
import com.exhibitday.Transport;
import com.exhibitday.models.Asset;
import com.exhibitday.models.ScopedAttachment;
import com.exhibitday.models.StatusResponse;
import com.exhibitday.requests.AssetsReservationsAttachmentsListRequest;
import com.exhibitday.requests.AssetsReservationsAttachmentsUploadRequest;
import java.util.LinkedHashMap;
import java.util.Map;

/** Calls for assets reservations attachments. */
public final class AssetsReservationsAttachmentsResource {
    private final Transport transport;

    AssetsReservationsAttachmentsResource(Transport transport) {
        this.transport = transport;
    }

    /**
     * Retrieve Asset Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long assetTypeId, long reservationId) { return list(assetTypeId, reservationId, new AssetsReservationsAttachmentsListRequest()); }

    /**
     * Retrieve Asset Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> list(long assetTypeId, long reservationId, AssetsReservationsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        query.put("reservation_id", reservationId);
        return transport.send(new Call("GET", "/v1/assets/reservations/attachments", Call.Retry.SAFE).query(query), Transport.page(ScopedAttachment.class));
    }

    /**
     * Retrieve Asset Reservation General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long assetTypeId, long reservationId) { return listAll(assetTypeId, reservationId, new AssetsReservationsAttachmentsListRequest()); }

    /**
     * Retrieve Asset Reservation General File Attachments. Reads every page for you, 100 records at a time as you loop. Limit and offset are ignored.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-attachments">API reference</a>
     */
    public Iterable<ScopedAttachment> listAll(long assetTypeId, long reservationId, AssetsReservationsAttachmentsListRequest request) {
        Map<String, Object> query = request.asMap();
        query.put("asset_type_id", assetTypeId);
        query.put("reservation_id", reservationId);
        return Transport.pages(values -> transport.<Page<ScopedAttachment>>send(new Call("GET", "/v1/assets/reservations/attachments", Call.Retry.SAFE).query(values), Transport.page(ScopedAttachment.class)), query, 100);
    }

    /**
     * Add Asset Reservation General File Attachments.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#post-v1-assets-reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(AssetsReservationsAttachmentsUploadRequest request) { return upload(request, null); }

    /**
     * Add Asset Reservation General File Attachments. Send the same idempotency key if you repeat the call later.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#post-v1-assets-reservations-attachments">API reference</a>
     */
    public Page<ScopedAttachment> upload(AssetsReservationsAttachmentsUploadRequest request, String idempotencyKey) {
        request.require("asset_type_id", "reservation_id", "file");
        return transport.send(new Call("POST", "/v1/assets/reservations/attachments", Call.Retry.SAFE_WITH_IDEMPOTENCY_KEY).form(request.asMap()).idempotencyKey(idempotencyKey), Transport.page(ScopedAttachment.class));
    }

    /**
     * Remove an Asset Reservation General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#delete-v1-assets-reservations-attachments">API reference</a>
     */
    public StatusResponse delete(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.send(new Call("DELETE", "/v1/assets/reservations/attachments", Call.Retry.SAFE).query(query), Transport.type(StatusResponse.class));
    }

    /**
     * Download an Asset Reservation General File Attachment.
     *
     * @see <a href="https://api.exhibitday.com/Help/V1?epf=5&amp;topic=reservations#get-v1-assets-reservations-attachments-download">API reference</a>
     */
    public DownloadedFile download(long id) {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("id", id);
        return transport.download(new Call("GET", "/v1/assets/reservations/attachments/download", Call.Retry.SAFE).query(query));
    }
}
