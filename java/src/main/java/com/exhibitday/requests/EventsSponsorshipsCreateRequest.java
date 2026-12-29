// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.sponsorships.create. */
public final class EventsSponsorshipsCreateRequest extends RequestValues {
    /** Required. The id of the Event in your workspace to add the Sponsorship to. */
    public EventsSponsorshipsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsSponsorshipsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The Sponsorship name, up to 300 characters. It can't be blank. */
    public EventsSponsorshipsCreateRequest name(String value) { put("name", value); return this; }

    /** Whether the Sponsorship still needs to be acquired. Optional when adding a Sponsorship: omitted, blank or null means Need to Acquire. Choosing Need to Acquire clears the acquisition date and agreement or confirmation number, while keeping financial details. */
    public EventsSponsorshipsCreateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsSponsorshipsCreateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** Send plain text for notes; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest notes(String value) { put("notes", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
    public EventsSponsorshipsCreateRequest acquireByDate(String value) { put("acquire_by_date", value); return this; }

    /** The Sponsorship's payment status. Omit for N/A; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. Payment status can be recorded for either acquisition status. */
    public EventsSponsorshipsCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsSponsorshipsCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. This date applies regardless of acquisition or payment status. */
    public EventsSponsorshipsCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
    public EventsSponsorshipsCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the payment status is Partially Paid (`payment_status_id=2`). With any other status, supplying either this date or the payment status clears the date. */
    public EventsSponsorshipsCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** A calendar date in YYYY-MM-DD format, without a time or time zone. On PATCH, an omitted or blank value keeps the current date, and `null` clears it. Applies only when the acquisition status is Already Acquired (`acquisition_status_id=2`). */
    public EventsSponsorshipsCreateRequest acquiredDate(String value) { put("acquired_date", value); return this; }

    /** The agreement or confirmation number, up to 200 characters. This applies only to Already Acquired (acquisition_status_id=2); otherwise it is cleared when the acquisition status, date or agreement information is supplied. On PATCH, an omitted or blank value keeps it; null clears it. */
    public EventsSponsorshipsCreateRequest agreementConfirmationNumber(String value) { put("agreement_confirmation_number", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest organizerProvider(String value) { put("organizer_provider", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest contactName(String value) { put("contact_name", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest contactEmail(String value) { put("contact_email", value); return this; }

    /** Up to 200 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest contactPhone(String value) { put("contact_phone", value); return this; }

    /** Up to 2000 characters. On PATCH, an omitted or blank value keeps it; null clears it. This applies to either acquisition status. */
    public EventsSponsorshipsCreateRequest portalUrl(String value) { put("portal_url", value); return this; }

    /** Send plain text for benefits inclusions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest benefitsInclusions(String value) { put("benefits_inclusions", value); return this; }

    /** Send plain text for coverage placement details; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest coveragePlacementDetails(String value) { put("coverage_placement_details", value); return this; }

    /** Send plain text for conditions restrictions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest conditionsRestrictions(String value) { put("conditions_restrictions", value); return this; }

    /** Send plain text for materials contributions required; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest materialsContributionsRequired(String value) { put("materials_contributions_required", value); return this; }

    /** Send plain text for submission delivery instructions; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest submissionDeliveryInstructions(String value) { put("submission_delivery_instructions", value); return this; }

    /** Send plain text for key dates deadlines; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest keyDatesDeadlines(String value) { put("key_dates_deadlines", value); return this; }

    /** Send plain text for benefits received outstanding; line breaks are kept. If you send HTML, only its text is saved. The text must fit within 30,000 characters both when saved and when counted by the Sponsorship editor in ExhibitDay; formatting and encoded characters count toward those limits. */
    public EventsSponsorshipsCreateRequest benefitsReceivedOutstanding(String value) { put("benefits_received_outstanding", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsSponsorshipsCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsSponsorshipsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsSponsorshipsCreateRequest clear(String name) { put(name, null); return this; }
}
