// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.boothServices.invoice.replace. */
public final class EventsBoothServicesInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
    public EventsBoothServicesInvoiceReplaceRequest boothServiceId(Long value) { put("booth_service_id", value); return this; }

    public EventsBoothServicesInvoiceReplaceRequest boothServiceId(long value) { put("booth_service_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsBoothServicesInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
