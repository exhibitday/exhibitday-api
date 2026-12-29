// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.travelReservations.update. */
public final class EventsTravelReservationsUpdateRequest extends RequestValues {
    /** Required. The ID of the Travel Reservation. */
    public EventsTravelReservationsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsTravelReservationsUpdateRequest id(long value) { put("id", value); return this; }

    /** The transportation or lodging type. Choose a type currently returned by GET /v1/references/travel_reservation_types. Omit or leave blank to keep it; null cannot clear it. Changing type clears details not used by the new type. */
    public EventsTravelReservationsUpdateRequest reservationTypeId(Long value) { put("reservation_type_id", value); return this; }

    public EventsTravelReservationsUpdateRequest reservationTypeId(long value) { put("reservation_type_id", value); return this; }

    /** The reservation's booking status. Omit or leave blank to keep it; null means Not Specified. */
    public EventsTravelReservationsUpdateRequest bookingStatusId(Long value) { put("booking_status_id", value); return this; }

    public EventsTravelReservationsUpdateRequest bookingStatusId(long value) { put("booking_status_id", value); return this; }

    /** The date by which you want to book the reservation. */
    public EventsTravelReservationsUpdateRequest bookByDate(String value) { put("book_by_date", value); return this; }

    /** The date the reservation was booked. */
    public EventsTravelReservationsUpdateRequest dateBooked(String value) { put("date_booked", value); return this; }

    /** A link to book or manage the reservation. */
    public EventsTravelReservationsUpdateRequest bookingUrl(String value) { put("booking_url", value); return this; }

    /** Instructions for canceling the reservation. */
    public EventsTravelReservationsUpdateRequest cancellationInstructions(String value) { put("cancellation_instructions", value); return this; }

    /** The drop-off location for Automobile or Other Transportation. */
    public EventsTravelReservationsUpdateRequest vehicleDropOffLocation(String value) { put("vehicle_drop_off_location", value); return this; }

    /** The confirmation or reservation number. */
    public EventsTravelReservationsUpdateRequest reservationNumber(String value) { put("reservation_number", value); return this; }

    /** The outbound airline, transport operator, rental company or lodging name. */
    public EventsTravelReservationsUpdateRequest originVendorName(String value) { put("origin_vendor_name", value); return this; }

    /** The outbound flight number. */
    public EventsTravelReservationsUpdateRequest originFlightNumber(String value) { put("origin_flight_number", value); return this; }

    /** The outbound class or seat information, vehicle type or lodging room information. */
    public EventsTravelReservationsUpdateRequest originReservationItemInfo(String value) { put("origin_reservation_item_info", value); return this; }

    /** The outbound departure airport or station. */
    public EventsTravelReservationsUpdateRequest originCheckinLocation(String value) { put("origin_checkin_location", value); return this; }

    /** The outbound departure, vehicle pickup or lodging check-in date. */
    public EventsTravelReservationsUpdateRequest originCheckinDate(String value) { put("origin_checkin_date", value); return this; }

    /** The local outbound departure, vehicle pickup or lodging check-in time. */
    public EventsTravelReservationsUpdateRequest originCheckinTime(String value) { put("origin_checkin_time", value); return this; }

    /** Outbound layover or connection information. */
    public EventsTravelReservationsUpdateRequest originReservationDetails(String value) { put("origin_reservation_details", value); return this; }

    /** The outbound arrival airport or station. */
    public EventsTravelReservationsUpdateRequest originDestinationLocation(String value) { put("origin_destination_location", value); return this; }

    /** The outbound arrival date. */
    public EventsTravelReservationsUpdateRequest originDestinationDate(String value) { put("origin_destination_date", value); return this; }

    /** The local outbound arrival time. */
    public EventsTravelReservationsUpdateRequest originDestinationTime(String value) { put("origin_destination_time", value); return this; }

    /** Outbound arrival information, pickup notes or lodging check-in information. */
    public EventsTravelReservationsUpdateRequest originReservationFinalDetails(String value) { put("origin_reservation_final_details", value); return this; }

    /** The return airline or transport operator. */
    public EventsTravelReservationsUpdateRequest returnVendorName(String value) { put("return_vendor_name", value); return this; }

    /** The return flight number. */
    public EventsTravelReservationsUpdateRequest returnFlightNumber(String value) { put("return_flight_number", value); return this; }

    /** The return class, cabin or seat information. */
    public EventsTravelReservationsUpdateRequest returnReservationItemInfo(String value) { put("return_reservation_item_info", value); return this; }

    /** The return departure airport or station. */
    public EventsTravelReservationsUpdateRequest returnCheckinLocation(String value) { put("return_checkin_location", value); return this; }

    /** The return departure, vehicle drop-off or lodging check-out date. */
    public EventsTravelReservationsUpdateRequest returnCheckinDate(String value) { put("return_checkin_date", value); return this; }

    /** The local return departure, vehicle drop-off or lodging check-out time. */
    public EventsTravelReservationsUpdateRequest returnCheckinTime(String value) { put("return_checkin_time", value); return this; }

    /** Return layover or connection information. */
    public EventsTravelReservationsUpdateRequest returnReservationDetails(String value) { put("return_reservation_details", value); return this; }

    /** The return arrival airport or station. */
    public EventsTravelReservationsUpdateRequest returnDestinationLocation(String value) { put("return_destination_location", value); return this; }

    /** The return arrival date. */
    public EventsTravelReservationsUpdateRequest returnDestinationDate(String value) { put("return_destination_date", value); return this; }

    /** The local return arrival time. */
    public EventsTravelReservationsUpdateRequest returnDestinationTime(String value) { put("return_destination_time", value); return this; }

    /** Return arrival information, drop-off notes or lodging check-out information. */
    public EventsTravelReservationsUpdateRequest returnReservationFinalDetails(String value) { put("return_reservation_final_details", value); return this; }

    /** The pickup or lodging address. */
    public EventsTravelReservationsUpdateRequest originVendorAddress(String value) { put("origin_vendor_address", value); return this; }

    /** Notes about this Travel Reservation. */
    public EventsTravelReservationsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The reservation's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsTravelReservationsUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsTravelReservationsUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The reservation payment due date. */
    public EventsTravelReservationsUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsTravelReservationsUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsTravelReservationsUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the reservation payment. */
    public EventsTravelReservationsUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The people associated with this reservation. */
    public EventsTravelReservationsUpdateRequest taggedUserIds(List<String> value) { put("tagged_user_ids", value); return this; }

    /** Whether to notify newly tagged people. */
    public EventsTravelReservationsUpdateRequest notifyTaggedUsers(Boolean value) { put("notify_tagged_users", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsTravelReservationsUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsTravelReservationsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision from an earlier read of this Travel Reservation. */
    public EventsTravelReservationsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsUpdateRequest clear(String name) { put(name, null); return this; }
}
