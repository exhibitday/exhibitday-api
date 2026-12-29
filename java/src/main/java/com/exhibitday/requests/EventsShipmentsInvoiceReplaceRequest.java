// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.shipments.invoice.replace. */
public final class EventsShipmentsInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Shipment, from Retrieve Shipments (GET /v1/events/shipments) or its add response. */
    public EventsShipmentsInvoiceReplaceRequest shipmentId(Long value) { put("shipment_id", value); return this; }

    public EventsShipmentsInvoiceReplaceRequest shipmentId(long value) { put("shipment_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsShipmentsInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsShipmentsInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
