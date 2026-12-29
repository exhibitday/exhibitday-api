// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.staff.update. */
public final class EventsStaffUpdateRequest extends RequestValues {
    /** Required. The ID of the attendee / registration record. */
    public EventsStaffUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsStaffUpdateRequest id(long value) { put("id", value); return this; }

    /** The person or resource assigned to this registration. */
    public EventsStaffUpdateRequest attendeeUserId(String value) { put("attendee_user_id", value); return this; }

    /** The assigned person's attendee role. */
    public EventsStaffUpdateRequest attendeeRoleId(Long value) { put("attendee_role_id", value); return this; }

    public EventsStaffUpdateRequest attendeeRoleId(long value) { put("attendee_role_id", value); return this; }

    /** Whether the assigned person attends onsite or remotely. Omit or leave blank to keep it; null means Not Specified. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so. */
    public EventsStaffUpdateRequest attendanceFormatId(Long value) { put("attendance_format_id", value); return this; }

    public EventsStaffUpdateRequest attendanceFormatId(long value) { put("attendance_format_id", value); return this; }

    /** Notes about this attendee or registration. */
    public EventsStaffUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The registration or ticket link. */
    public EventsStaffUpdateRequest registrationUrl(String value) { put("registration_url", value); return this; }

    /** The registration or ticket type. */
    public EventsStaffUpdateRequest registrationType(String value) { put("registration_type", value); return this; }

    /** The registration confirmation or reference number. */
    public EventsStaffUpdateRequest registrationConfirmationNumber(String value) { put("registration_confirmation_number", value); return this; }

    /** The registration's payment status. Omit or leave blank to keep it; null cannot clear it. A status other than Partially Paid clears the next partial payment due date. */
    public EventsStaffUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsStaffUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The registration payment due date. */
    public EventsStaffUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsStaffUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsStaffUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the registration payment. */
    public EventsStaffUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsStaffUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsStaffUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Whether to send the usual assignment email to a newly assigned person. */
    public EventsStaffUpdateRequest notifyAttendee(Boolean value) { put("notify_attendee", value); return this; }

    /** The record_revision from an earlier read of this registration. */
    public EventsStaffUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsStaffUpdateRequest clear(String name) { put(name, null); return this; }
}
