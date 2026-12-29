// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.boothServices.invoice.upload. */
public final class EventsBoothServicesInvoiceUploadRequest extends RequestValues {
    /** Required. The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
    public EventsBoothServicesInvoiceUploadRequest boothServiceId(Long value) { put("booth_service_id", value); return this; }

    public EventsBoothServicesInvoiceUploadRequest boothServiceId(long value) { put("booth_service_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsBoothServicesInvoiceUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesInvoiceUploadRequest clear(String name) { put(name, null); return this; }
}
