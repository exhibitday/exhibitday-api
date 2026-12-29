// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.travelReservations.invoice.replace. */
public final class EventsTravelReservationsInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Travel Reservation, from Retrieve Travel Reservations (GET /v1/events/travel_reservations) or its add response. */
    public EventsTravelReservationsInvoiceReplaceRequest travelReservationId(Long value) { put("travel_reservation_id", value); return this; }

    public EventsTravelReservationsInvoiceReplaceRequest travelReservationId(long value) { put("travel_reservation_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsTravelReservationsInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
