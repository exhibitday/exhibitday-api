// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.staff.create. */
public final class EventsStaffCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsStaffCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsStaffCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** The person or resource assigned to this registration. */
    public EventsStaffCreateRequest attendeeUserId(String value) { put("attendee_user_id", value); return this; }

    /** The assigned person's attendee role. */
    public EventsStaffCreateRequest attendeeRoleId(Long value) { put("attendee_role_id", value); return this; }

    public EventsStaffCreateRequest attendeeRoleId(long value) { put("attendee_role_id", value); return this; }

    /** Whether the assigned person attends onsite or remotely. Null means Not Specified. For an assigned person, omission uses the workspace's default. An unassigned entry always has no attendance format; a value sent for one is ignored, and the response includes a warning saying so. */
    public EventsStaffCreateRequest attendanceFormatId(Long value) { put("attendance_format_id", value); return this; }

    public EventsStaffCreateRequest attendanceFormatId(long value) { put("attendance_format_id", value); return this; }

    /** Notes about this attendee or registration. */
    public EventsStaffCreateRequest notes(String value) { put("notes", value); return this; }

    /** The registration or ticket link. */
    public EventsStaffCreateRequest registrationUrl(String value) { put("registration_url", value); return this; }

    /** The registration or ticket type. */
    public EventsStaffCreateRequest registrationType(String value) { put("registration_type", value); return this; }

    /** The registration confirmation or reference number. */
    public EventsStaffCreateRequest registrationConfirmationNumber(String value) { put("registration_confirmation_number", value); return this; }

    /** The registration's payment status. Omit or send null for N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsStaffCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsStaffCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The registration payment due date. */
    public EventsStaffCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsStaffCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsStaffCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the registration payment. */
    public EventsStaffCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsStaffCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsStaffCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Whether to send the usual assignment email to a newly assigned person. */
    public EventsStaffCreateRequest notifyAttendee(Boolean value) { put("notify_attendee", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsStaffCreateRequest clear(String name) { put(name, null); return this; }
}
