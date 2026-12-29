// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.playbookActivityCosts.update. */
public final class EventsPlaybookActivityCostsUpdateRequest extends RequestValues {
    /** Required. The ID of the cost in that activity. Use its ID from the cost list, Info or Create response; this is not an invoice or cost-allocation ID. */
    public EventsPlaybookActivityCostsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsPlaybookActivityCostsUpdateRequest id(long value) { put("id", value); return this; }

    /** A description for this cost, up to 400 characters. This is required on create and cannot be cleared. */
    public EventsPlaybookActivityCostsUpdateRequest description(String value) { put("description", value); return this; }

    /** Vendor Payee, up to 200 characters. */
    public EventsPlaybookActivityCostsUpdateRequest vendorPayee(String value) { put("vendor_payee", value); return this; }

    /** Reference Number, up to 200 characters. */
    public EventsPlaybookActivityCostsUpdateRequest referenceNumber(String value) { put("reference_number", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
    public EventsPlaybookActivityCostsUpdateRequest expenseDate(String value) { put("expense_date", value); return this; }

    /** Plain-text Notes, up to 80,000 characters as saved, including formatting and encoded characters. Line breaks are retained. An over-limit value is refused, never shortened. On PATCH, an omitted or blank value keeps the current Notes; null clears them. */
    public EventsPlaybookActivityCostsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The cost's payment status. Omit or leave blank to keep it; null cannot clear it. This does not change the recorded amount or attach an invoice. */
    public EventsPlaybookActivityCostsUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsPlaybookActivityCostsUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. */
    public EventsPlaybookActivityCostsUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
    public EventsPlaybookActivityCostsUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. Applies only when the payment status is Partially Paid. With any other status, supplying either this date or the payment status clears the date. */
    public EventsPlaybookActivityCostsUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Payment Notes, up to 200 characters. */
    public EventsPlaybookActivityCostsUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsPlaybookActivityCostsUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsPlaybookActivityCostsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public EventsPlaybookActivityCostsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivityCostsUpdateRequest clear(String name) { put(name, null); return this; }
}
