// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.shipments.attachments.upload. */
public final class EventsShipmentsAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response. */
    public EventsShipmentsAttachmentsUploadRequest shipmentId(Long value) { put("shipment_id", value); return this; }

    public EventsShipmentsAttachmentsUploadRequest shipmentId(long value) { put("shipment_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsShipmentsAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsShipmentsAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsShipmentsAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
