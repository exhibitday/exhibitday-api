// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.travelReservations.create. */
public final class EventsTravelReservationsCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsTravelReservationsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsTravelReservationsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The transportation or lodging type. Required when adding a reservation. Choose a type currently returned by GET /v1/references/travel_reservation_types. The selected type determines which travel-detail fields apply; blank or null is refused as missing. */
    public EventsTravelReservationsCreateRequest reservationTypeId(Long value) { put("reservation_type_id", value); return this; }

    public EventsTravelReservationsCreateRequest reservationTypeId(long value) { put("reservation_type_id", value); return this; }

    /** The reservation's booking status. Omit or send null for Not Specified. */
    public EventsTravelReservationsCreateRequest bookingStatusId(Long value) { put("booking_status_id", value); return this; }

    public EventsTravelReservationsCreateRequest bookingStatusId(long value) { put("booking_status_id", value); return this; }

    /** The date by which you want to book the reservation. */
    public EventsTravelReservationsCreateRequest bookByDate(String value) { put("book_by_date", value); return this; }

    /** The date the reservation was booked. */
    public EventsTravelReservationsCreateRequest dateBooked(String value) { put("date_booked", value); return this; }

    /** A link to book or manage the reservation. */
    public EventsTravelReservationsCreateRequest bookingUrl(String value) { put("booking_url", value); return this; }

    /** Instructions for canceling the reservation. */
    public EventsTravelReservationsCreateRequest cancellationInstructions(String value) { put("cancellation_instructions", value); return this; }

    /** The drop-off location for Automobile or Other Transportation. */
    public EventsTravelReservationsCreateRequest vehicleDropOffLocation(String value) { put("vehicle_drop_off_location", value); return this; }

    /** The confirmation or reservation number. */
    public EventsTravelReservationsCreateRequest reservationNumber(String value) { put("reservation_number", value); return this; }

    /** The outbound airline, transport operator, rental company or lodging name. */
    public EventsTravelReservationsCreateRequest originVendorName(String value) { put("origin_vendor_name", value); return this; }

    /** The outbound flight number. */
    public EventsTravelReservationsCreateRequest originFlightNumber(String value) { put("origin_flight_number", value); return this; }

    /** The outbound class or seat information, vehicle type or lodging room information. */
    public EventsTravelReservationsCreateRequest originReservationItemInfo(String value) { put("origin_reservation_item_info", value); return this; }

    /** The outbound departure airport or station. */
    public EventsTravelReservationsCreateRequest originCheckinLocation(String value) { put("origin_checkin_location", value); return this; }

    /** The outbound departure, vehicle pickup or lodging check-in date. */
    public EventsTravelReservationsCreateRequest originCheckinDate(String value) { put("origin_checkin_date", value); return this; }

    /** The local outbound departure, vehicle pickup or lodging check-in time. */
    public EventsTravelReservationsCreateRequest originCheckinTime(String value) { put("origin_checkin_time", value); return this; }

    /** Outbound layover or connection information. */
    public EventsTravelReservationsCreateRequest originReservationDetails(String value) { put("origin_reservation_details", value); return this; }

    /** The outbound arrival airport or station. */
    public EventsTravelReservationsCreateRequest originDestinationLocation(String value) { put("origin_destination_location", value); return this; }

    /** The outbound arrival date. */
    public EventsTravelReservationsCreateRequest originDestinationDate(String value) { put("origin_destination_date", value); return this; }

    /** The local outbound arrival time. */
    public EventsTravelReservationsCreateRequest originDestinationTime(String value) { put("origin_destination_time", value); return this; }

    /** Outbound arrival information, pickup notes or lodging check-in information. */
    public EventsTravelReservationsCreateRequest originReservationFinalDetails(String value) { put("origin_reservation_final_details", value); return this; }

    /** The return airline or transport operator. */
    public EventsTravelReservationsCreateRequest returnVendorName(String value) { put("return_vendor_name", value); return this; }

    /** The return flight number. */
    public EventsTravelReservationsCreateRequest returnFlightNumber(String value) { put("return_flight_number", value); return this; }

    /** The return class, cabin or seat information. */
    public EventsTravelReservationsCreateRequest returnReservationItemInfo(String value) { put("return_reservation_item_info", value); return this; }

    /** The return departure airport or station. */
    public EventsTravelReservationsCreateRequest returnCheckinLocation(String value) { put("return_checkin_location", value); return this; }

    /** The return departure, vehicle drop-off or lodging check-out date. */
    public EventsTravelReservationsCreateRequest returnCheckinDate(String value) { put("return_checkin_date", value); return this; }

    /** The local return departure, vehicle drop-off or lodging check-out time. */
    public EventsTravelReservationsCreateRequest returnCheckinTime(String value) { put("return_checkin_time", value); return this; }

    /** Return layover or connection information. */
    public EventsTravelReservationsCreateRequest returnReservationDetails(String value) { put("return_reservation_details", value); return this; }

    /** The return arrival airport or station. */
    public EventsTravelReservationsCreateRequest returnDestinationLocation(String value) { put("return_destination_location", value); return this; }

    /** The return arrival date. */
    public EventsTravelReservationsCreateRequest returnDestinationDate(String value) { put("return_destination_date", value); return this; }

    /** The local return arrival time. */
    public EventsTravelReservationsCreateRequest returnDestinationTime(String value) { put("return_destination_time", value); return this; }

    /** Return arrival information, drop-off notes or lodging check-out information. */
    public EventsTravelReservationsCreateRequest returnReservationFinalDetails(String value) { put("return_reservation_final_details", value); return this; }

    /** The pickup or lodging address. */
    public EventsTravelReservationsCreateRequest originVendorAddress(String value) { put("origin_vendor_address", value); return this; }

    /** Notes about this Travel Reservation. */
    public EventsTravelReservationsCreateRequest notes(String value) { put("notes", value); return this; }

    /** The reservation's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsTravelReservationsCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsTravelReservationsCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The reservation payment due date. */
    public EventsTravelReservationsCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsTravelReservationsCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsTravelReservationsCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the reservation payment. */
    public EventsTravelReservationsCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The people associated with this reservation. */
    public EventsTravelReservationsCreateRequest taggedUserIds(List<String> value) { put("tagged_user_ids", value); return this; }

    /** Whether to notify newly tagged people. */
    public EventsTravelReservationsCreateRequest notifyTaggedUsers(Boolean value) { put("notify_tagged_users", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsTravelReservationsCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsTravelReservationsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsTravelReservationsCreateRequest clear(String name) { put(name, null); return this; }
}
