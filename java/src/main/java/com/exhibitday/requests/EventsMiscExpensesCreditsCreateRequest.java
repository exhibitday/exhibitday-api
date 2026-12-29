// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.miscExpensesCredits.create. */
public final class EventsMiscExpensesCreditsCreateRequest extends RequestValues {
    /** Required. The id of the event you would like to add the miscellaneous expense/credit to. */
    public EventsMiscExpensesCreditsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsMiscExpensesCreditsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. A short description of the miscellaneous expense or credit, up to 400 characters. A longer description is refused, and the entry isn't added. */
    public EventsMiscExpensesCreditsCreateRequest description(String value) { put("description", value); return this; }

    /** The is_credit flag indicates whether or not the miscellaneous expense/credit you’re adding is a credit. For example, if you’re adding a partial credit the event organizer issued for a booth service, set the is_credit flag to true. Use true or false. If omitted or blank, the default is false. */
    public EventsMiscExpensesCreditsCreateRequest isCredit(Boolean value) { put("is_credit", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsMiscExpensesCreditsCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsMiscExpensesCreditsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The Payment Status Id for the miscellaneous expense/credit. Note: Payment status only applies to miscellaneous expenses. If you pass in a payment_status_id for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsMiscExpensesCreditsCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** Payment due date in YYYY-MM-DD format. Note: Payment Due Date only applies to miscellaneous expenses. If you pass in a payment_due_date for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsCreateRequest paymentDueDate(LocalDate value) { put("payment_due_date", value); return this; }

    /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
    public EventsMiscExpensesCreditsCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next payment due date in YYYY-MM-DD format. This field only applies to expenses with payment_status_id 2 (Partially Paid). It is ignored for credits and other payment statuses, and the response includes a warning saying so. A value that is not a valid date is rejected with an error. */
    public EventsMiscExpensesCreditsCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the payment for the expense. Note: Payment notes only apply to miscellaneous expenses. If you pass in a payment_notes for a miscellaneous credit (i.e., when the is_credit flag is set to true), it will be ignored, and the response includes a warning saying so. */
    public EventsMiscExpensesCreditsCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** Notes about the miscellaneous expense/credit. Only accepts plain text. Any html tags in the value you pass in will be stripped. New line characters will get replaced with a &lt;br/&gt; tag, and the text is stored HTML-encoded, so it is returned as HTML (a &lt; b comes back as a &amp;lt; b). */
    public EventsMiscExpensesCreditsCreateRequest notes(String value) { put("notes", value); return this; }

    /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). */
    public EventsMiscExpensesCreditsCreateRequest expenseDate(String value) { put("expense_date", value); return this; }

    /** The date of the expense, in YYYY-MM-DD format. On a credit this is the credit date (the website shows it as Credit Date). */
    public EventsMiscExpensesCreditsCreateRequest expenseDate(LocalDate value) { put("expense_date", value); return this; }

    /** Who was paid, up to 200 characters. On a credit this is who the credit is from (the website shows it as Credit From). Line breaks become spaces. A longer value is refused. */
    public EventsMiscExpensesCreditsCreateRequest vendorPayee(String value) { put("vendor_payee", value); return this; }

    /** A reference such as an invoice, order or receipt number, up to 200 characters. A longer value is refused. */
    public EventsMiscExpensesCreditsCreateRequest referenceNumber(String value) { put("reference_number", value); return this; }

    /** The full list of people tagged on this expense or credit, as a JSON array of unique user or Resource IDs from your workspace's active users and Resources. Omit it to tag nobody. Existing tags keep their notification state. */
    public EventsMiscExpensesCreditsCreateRequest taggedUserIds(List<String> value) { put("tagged_user_ids", value); return this; }

    /** Whether people newly tagged by this request receive the usual tagging email, subject to their email settings. True when omitted or blank. False suppresses the email only for tags added by this request; existing tags are unchanged. This option is not stored on the record. JSON null is refused. */
    public EventsMiscExpensesCreditsCreateRequest notifyTaggedUsers(Boolean value) { put("notify_tagged_users", value); return this; }

    /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. */
    public EventsMiscExpensesCreditsCreateRequest expectedCreditDate(String value) { put("expected_credit_date", value); return this; }

    /** Credits only: the date the credit is expected, in YYYY-MM-DD format. Sent for an expense, it is ignored with a warning. */
    public EventsMiscExpensesCreditsCreateRequest expectedCreditDate(LocalDate value) { put("expected_credit_date", value); return this; }

    /** Credits only: the credit status. One of 1 (Not Credited Yet), 2 (Partially Credited), 3 (Credited in Full). Sent for an expense, it is ignored with a warning. */
    public EventsMiscExpensesCreditsCreateRequest creditStatusId(Long value) { put("credit_status_id", value); return this; }

    public EventsMiscExpensesCreditsCreateRequest creditStatusId(long value) { put("credit_status_id", value); return this; }

    /** Credits only: notes about the credit, up to 200 characters. Line breaks become spaces. A longer value is refused. Sent for an expense, it is ignored with a warning. */
    public EventsMiscExpensesCreditsCreateRequest creditNotes(String value) { put("credit_notes", value); return this; }

    /** The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsCreateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsCreateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsCreateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsCreateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. This field is typically used to store metadata or information about a particular miscellaneous expense/credit (e.g., the "external id" of the expense from another system you're integrating with). */
    public EventsMiscExpensesCreditsCreateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsMiscExpensesCreditsCreateRequest clear(String name) { put(name, null); return this; }
}
