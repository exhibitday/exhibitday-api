// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for assets.reservations.attachments.upload. */
public final class AssetsReservationsAttachmentsUploadRequest extends RequestValues {
    /** Required. The type of Asset being reserved. Capital tracks one item; Collateral tracks quantities. */
    public AssetsReservationsAttachmentsUploadRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsReservationsAttachmentsUploadRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** Required. The ID of the Asset Reservation, from Retrieve Asset Reservations (GET /v1/assets/reservations) or its add response. */
    public AssetsReservationsAttachmentsUploadRequest reservationId(Long value) { put("reservation_id", value); return this; }

    public AssetsReservationsAttachmentsUploadRequest reservationId(long value) { put("reservation_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public AssetsReservationsAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public AssetsReservationsAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsReservationsAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
