// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.boothServices.attachments.upload. */
public final class EventsBoothServicesAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Booth Service, from Retrieve Booth Services (GET /v1/events/booth_services) or its add response. */
    public EventsBoothServicesAttachmentsUploadRequest boothServiceId(Long value) { put("booth_service_id", value); return this; }

    public EventsBoothServicesAttachmentsUploadRequest boothServiceId(long value) { put("booth_service_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsBoothServicesAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsBoothServicesAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
