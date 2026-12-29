// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.sponsorships.update. */
public final class EventsSponsorshipsUpdateRequest extends RequestValues {
    /** Required. The ID of the Sponsorship to update. Use the id from Retrieve Sponsorships (GET /v1/events/sponsorships) or from the add response. */
    public EventsSponsorshipsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsSponsorshipsUpdateRequest id(long value) { put("id", value); return this; }

    /** The Sponsorship name, up to 300 characters. Omit or leave blank to keep the current name. The name can't be cleared. */
    public EventsSponsorshipsUpdateRequest name(String value) { put("name", value); return this; }

    /** Whether the Sponsorship still needs to be acquired. Omit or leave blank to keep it; null is refused. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details. */
    public EventsSponsorshipsUpdateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsSponsorshipsUpdateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
    public EventsSponsorshipsUpdateRequest acquireByDate(String value) { put("acquire_by_date", value); return this; }

    /** The Sponsorship's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status. */
    public EventsSponsorshipsUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsSponsorshipsUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
    public EventsSponsorshipsUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
    public EventsSponsorshipsUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
    public EventsSponsorshipsUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`). */
    public EventsSponsorshipsUpdateRequest acquiredDate(String value) { put("acquired_date", value); return this; }

    /** The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it. */
    public EventsSponsorshipsUpdateRequest agreementConfirmationNumber(String value) { put("agreement_confirmation_number", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest organizerProvider(String value) { put("organizer_provider", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest contactName(String value) { put("contact_name", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest contactEmail(String value) { put("contact_email", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest contactPhone(String value) { put("contact_phone", value); return this; }

    /** Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsUpdateRequest portalUrl(String value) { put("portal_url", value); return this; }

    /** Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest benefitsInclusions(String value) { put("benefits_inclusions", value); return this; }

    /** Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest coveragePlacementDetails(String value) { put("coverage_placement_details", value); return this; }

    /** Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest conditionsRestrictions(String value) { put("conditions_restrictions", value); return this; }

    /** Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest materialsContributionsRequired(String value) { put("materials_contributions_required", value); return this; }

    /** Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest submissionDeliveryInstructions(String value) { put("submission_delivery_instructions", value); return this; }

    /** Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest keyDatesDeadlines(String value) { put("key_dates_deadlines", value); return this; }

    /** Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsUpdateRequest benefitsReceivedOutstanding(String value) { put("benefits_received_outstanding", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsSponsorshipsUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsSponsorshipsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public EventsSponsorshipsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsUpdateRequest clear(String name) { put(name, null); return this; }
}
