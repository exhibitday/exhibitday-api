// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.travelReservations.invoice.upload. */
public final class EventsTravelReservationsInvoiceUploadRequest extends RequestValues {
    /** Required. The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
    public EventsTravelReservationsInvoiceUploadRequest travelReservationId(Long value) { put("travel_reservation_id", value); return this; }

    public EventsTravelReservationsInvoiceUploadRequest travelReservationId(long value) { put("travel_reservation_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsTravelReservationsInvoiceUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsInvoiceUploadRequest clear(String name) { put(name, null); return this; }
}
