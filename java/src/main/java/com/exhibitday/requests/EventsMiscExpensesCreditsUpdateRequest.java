// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.miscExpensesCredits.update. */
public final class EventsMiscExpensesCreditsUpdateRequest extends RequestValues {
    /** Required. The id of the event miscellaneous expense/credit you would like to update. */
    public EventsMiscExpensesCreditsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsMiscExpensesCreditsUpdateRequest id(long value) { put("id", value); return this; }

    /** A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and nothing is changed. If a saved description is already over the limit, an update can keep or shorten it but can't make it longer. */
    public EventsMiscExpensesCreditsUpdateRequest description(String value) { put("description", value); return this; }

    /** Whether this record is a credit. Use true or false. Blank leaves the current type unchanged. An actual expense/credit conversion clears financial details belonging to the previous type while preserving amount, allocations, description and other applicable fields. */
    public EventsMiscExpensesCreditsUpdateRequest isCredit(Boolean value) { put("is_credit", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsMiscExpensesCreditsUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsMiscExpensesCreditsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsMiscExpensesCreditsUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsUpdateRequest paymentDueDate(LocalDate value) { put("payment_due_date", value); return this; }

    /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
    public EventsMiscExpensesCreditsUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
    public EventsMiscExpensesCreditsUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a &lt;br/&gt; tag, and the text is stored HTML-encoded, so it is returned as HTML (a &lt; b comes back as a &amp;lt; b). */
    public EventsMiscExpensesCreditsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest expenseDate(String value) { put("expense_date", value); return this; }

    /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest expenseDate(LocalDate value) { put("expense_date", value); return this; }

    /** Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest vendorPayee(String value) { put("vendor_payee", value); return this; }

    /** A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest referenceNumber(String value) { put("reference_number", value); return this; }

    /** The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it (or send an empty value) to keep the current people; null or [] removes all tags. Existing tags keep their notification state. */
    public EventsMiscExpensesCreditsUpdateRequest taggedUserIds(List<String> value) { put("tagged_user_ids", value); return this; }

    /** Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused. */
    public EventsMiscExpensesCreditsUpdateRequest notifyTaggedUsers(Boolean value) { put("notify_tagged_users", value); return this; }

    /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest expectedCreditDate(String value) { put("expected_credit_date", value); return this; }

    /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest expectedCreditDate(LocalDate value) { put("expected_credit_date", value); return this; }

    /** Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest creditStatusId(Long value) { put("credit_status_id", value); return this; }

    public EventsMiscExpensesCreditsUpdateRequest creditStatusId(long value) { put("credit_status_id", value); return this; }

    /** Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. An empty value leaves it unchanged; null clears it. */
    public EventsMiscExpensesCreditsUpdateRequest creditNotes(String value) { put("credit_notes", value); return this; }

    /** The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsUpdateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsUpdateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsUpdateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsUpdateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsUpdateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public EventsMiscExpensesCreditsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsMiscExpensesCreditsUpdateRequest clear(String name) { put(name, null); return this; }
}
