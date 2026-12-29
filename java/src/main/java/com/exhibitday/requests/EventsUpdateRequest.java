// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.update. */
public final class EventsUpdateRequest extends RequestValues {
    /** Required. The ID of the Event you want to update. */
    public EventsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsUpdateRequest id(long value) { put("id", value); return this; }

    /** The new Event name. */
    public EventsUpdateRequest name(String value) { put("name", value); return this; }

    /** The Event's new start date. */
    public EventsUpdateRequest startDate(String value) { put("start_date", value); return this; }

    /** The Event's new start date. */
    public EventsUpdateRequest startDate(LocalDate value) { put("start_date", value); return this; }

    /** The Event's new end date. */
    public EventsUpdateRequest endDate(String value) { put("end_date", value); return this; }

    /** The Event's new end date. */
    public EventsUpdateRequest endDate(LocalDate value) { put("end_date", value); return this; }

    /** The new Participation Status ID. */
    public EventsUpdateRequest participationTypeId(Long value) { put("participation_type_id", value); return this; }

    public EventsUpdateRequest participationTypeId(long value) { put("participation_type_id", value); return this; }

    /** The new Event format. Omit or leave blank to keep it. JSON `null` is refused because an Event must have a format. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored. */
    public EventsUpdateRequest formatId(Long value) { put("format_id", value); return this; }

    public EventsUpdateRequest formatId(long value) { put("format_id", value); return this; }

    /** The new star rating. Omit or leave blank to keep it; `null` removes all stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted. */
    public EventsUpdateRequest starRating(BigDecimal value) { put("star_rating", value); return this; }

    /** The complete list of Event tags, as a comma-separated list or a JSON array of names. */
    public EventsUpdateRequest tags(String value) { put("tags", value); return this; }

    /** The Event website URL. */
    public EventsUpdateRequest websiteUrl(String value) { put("website_url", value); return this; }

    /** The venue name. */
    public EventsUpdateRequest venueName(String value) { put("venue_name", value); return this; }

    /** The venue address. */
    public EventsUpdateRequest venueAddress(String value) { put("venue_address", value); return this; }

    /** Your booth dimensions or size. */
    public EventsUpdateRequest boothSize(String value) { put("booth_size", value); return this; }

    /** Your booth number. */
    public EventsUpdateRequest boothNumber(String value) { put("booth_number", value); return this; }

    /** The notes shown on the Event's Information tab. */
    public EventsUpdateRequest eventNotes(String value) { put("event_notes", value); return this; }

    /** The notes shown on the Event's Booth tab. */
    public EventsUpdateRequest boothNotes(String value) { put("booth_notes", value); return this; }

    /** The notes shown on the Event's Budget tab. */
    public EventsUpdateRequest budgetNotes(String value) { put("budget_notes", value); return this; }

    /** The notes shown on the Event's ROI tab. */
    public EventsUpdateRequest roiNotes(String value) { put("roi_notes", value); return this; }

    /** The Booth Reservation cost, as a number or cost object. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationCost(CostInput value) { put("booth_reservation_cost", value); return this; }

    /** The Booth Reservation cost, as a number or cost object. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationCost(BigDecimal value) { put("booth_reservation_cost", value); return this; }

    /** The Booth Reservation payment status. Omit or leave blank to keep it; null resets it to N/A. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationPaymentStatusId(Long value) { put("booth_reservation_payment_status_id", value); return this; }

    public EventsUpdateRequest boothReservationPaymentStatusId(long value) { put("booth_reservation_payment_status_id", value); return this; }

    /** The Booth Reservation payment due date. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationPaymentDueDate(String value) { put("booth_reservation_payment_due_date", value); return this; }

    /** The Booth Reservation payment due date. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationPaymentDueDate(LocalDate value) { put("booth_reservation_payment_due_date", value); return this; }

    /** The next partial payment date for the Booth Reservation. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationNextPaymentDueDate(String value) { put("booth_reservation_next_payment_due_date", value); return this; }

    /** The next partial payment date for the Booth Reservation. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationNextPaymentDueDate(LocalDate value) { put("booth_reservation_next_payment_due_date", value); return this; }

    /** Notes about the Booth Reservation payment. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsUpdateRequest boothReservationPaymentNotes(String value) { put("booth_reservation_payment_notes", value); return this; }

    /** The Booth tab reservation status. */
    public EventsUpdateRequest boothReservationStatusId(Long value) { put("booth_reservation_status_id", value); return this; }

    public EventsUpdateRequest boothReservationStatusId(long value) { put("booth_reservation_status_id", value); return this; }

    /** The Booth tab reserve-by date. */
    public EventsUpdateRequest boothReserveByDate(String value) { put("booth_reserve_by_date", value); return this; }

    /** The Booth tab reserve-by date. */
    public EventsUpdateRequest boothReserveByDate(LocalDate value) { put("booth_reserve_by_date", value); return this; }

    /** The Booth tab date reserved. */
    public EventsUpdateRequest boothDateReserved(String value) { put("booth_date_reserved", value); return this; }

    /** The Booth tab date reserved. */
    public EventsUpdateRequest boothDateReserved(LocalDate value) { put("booth_date_reserved", value); return this; }

    /** The Booth Reservation budget for this Event. */
    public EventsUpdateRequest budgetBoothReservation(BigDecimal value) { put("budget_booth_reservation", value); return this; }

    /** The Booth Services budget for this Event. */
    public EventsUpdateRequest budgetBoothServices(BigDecimal value) { put("budget_booth_services", value); return this; }

    /** The Attendee / Registration budget for this Event. */
    public EventsUpdateRequest budgetAttendeeRegistrations(BigDecimal value) { put("budget_attendee_registrations", value); return this; }

    /** The Travel budget for this Event. */
    public EventsUpdateRequest budgetTravel(BigDecimal value) { put("budget_travel", value); return this; }

    /** The Giveaways budget for this Event. */
    public EventsUpdateRequest budgetGiveaways(BigDecimal value) { put("budget_giveaways", value); return this; }

    /** The Shipments budget for this Event. */
    public EventsUpdateRequest budgetShipments(BigDecimal value) { put("budget_shipments", value); return this; }

    /** The Event Activities budget (costs on the Playbook tab) for this Event. */
    public EventsUpdateRequest budgetEventActivities(BigDecimal value) { put("budget_event_activities", value); return this; }

    /** The Misc. Expenses budget for this Event. */
    public EventsUpdateRequest budgetMiscExpenses(BigDecimal value) { put("budget_misc_expenses", value); return this; }

    /** The Sponsorships budget for this Event. */
    public EventsUpdateRequest budgetSponsorships(BigDecimal value) { put("budget_sponsorships", value); return this; }

    /** The number of leads generated attributable to this Event. */
    public EventsUpdateRequest roiNumLeads(BigDecimal value) { put("roi_num_leads", value); return this; }

    /** The number of Booth impressions or walk-bys attributable to this Event. */
    public EventsUpdateRequest roiNumImpressionsBooth(BigDecimal value) { put("roi_num_impressions_booth", value); return this; }

    /** The number of Sponsorship impressions attributable to this Event. */
    public EventsUpdateRequest roiNumImpressionsSponsorships(BigDecimal value) { put("roi_num_impressions_sponsorships", value); return this; }

    /** The number of social or traditional media impressions attributable to this Event. */
    public EventsUpdateRequest roiNumImpressionsMedia(BigDecimal value) { put("roi_num_impressions_media", value); return this; }

    /** The number of meetings with existing customers attributable to this Event. */
    public EventsUpdateRequest roiNumMeetingsExistingCustomers(BigDecimal value) { put("roi_num_meetings_existing_customers", value); return this; }

    /** The number of meetings with new or potential customers attributable to this Event. */
    public EventsUpdateRequest roiNumMeetingsNewCustomers(BigDecimal value) { put("roi_num_meetings_new_customers", value); return this; }

    /** The sales amount already closed and attributable to this Event. */
    public EventsUpdateRequest roiAmountActualSales(BigDecimal value) { put("roi_amount_actual_sales", value); return this; }

    /** The additional potential sales amount attributable to this Event. */
    public EventsUpdateRequest roiAmountPotentialSales(BigDecimal value) { put("roi_amount_potential_sales", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsUpdateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsUpdateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsUpdateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsUpdateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsUpdateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** The record_revision from your last read. Send it to avoid overwriting a later change. */
    public EventsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsUpdateRequest clear(String name) { put(name, null); return this; }
}
