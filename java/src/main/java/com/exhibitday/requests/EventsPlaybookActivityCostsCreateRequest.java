// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.playbookActivityCosts.create. */
public final class EventsPlaybookActivityCostsCreateRequest extends RequestValues {
    /** Required. The ID of the Playbook activity in that event. Use its ID from the activity list, Info or Create response. */
    public EventsPlaybookActivityCostsCreateRequest playbookActivityId(Long value) { put("playbook_activity_id", value); return this; }

    public EventsPlaybookActivityCostsCreateRequest playbookActivityId(long value) { put("playbook_activity_id", value); return this; }

    /** Required. A description for this cost, up to 400 characters. This is required on create and cannot be cleared. */
    public EventsPlaybookActivityCostsCreateRequest description(String value) { put("description", value); return this; }

    /** Vendor Payee, up to 200 characters. */
    public EventsPlaybookActivityCostsCreateRequest vendorPayee(String value) { put("vendor_payee", value); return this; }

    /** Reference Number, up to 200 characters. */
    public EventsPlaybookActivityCostsCreateRequest referenceNumber(String value) { put("reference_number", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
    public EventsPlaybookActivityCostsCreateRequest expenseDate(String value) { put("expense_date", value); return this; }

    /** Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them. */
    public EventsPlaybookActivityCostsCreateRequest notes(String value) { put("notes", value); return this; }

    /** The cost's payment status. Omit or send null for N/A. This does not change the recorded amount or attach an invoice. */
    public EventsPlaybookActivityCostsCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsPlaybookActivityCostsCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
    public EventsPlaybookActivityCostsCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
    public EventsPlaybookActivityCostsCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
    public EventsPlaybookActivityCostsCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Payment Notes, up to 200 characters. */
    public EventsPlaybookActivityCostsCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsPlaybookActivityCostsCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsPlaybookActivityCostsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivityCostsCreateRequest clear(String name) { put(name, null); return this; }
}
