// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.travelReservations.attachments.upload. */
public final class EventsTravelReservationsAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
    public EventsTravelReservationsAttachmentsUploadRequest travelReservationId(Long value) { put("travel_reservation_id", value); return this; }

    public EventsTravelReservationsAttachmentsUploadRequest travelReservationId(long value) { put("travel_reservation_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsTravelReservationsAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsTravelReservationsAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
