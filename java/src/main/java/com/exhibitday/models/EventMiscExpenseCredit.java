// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** EventMiscExpenseCredit record. */
public final class EventMiscExpenseCredit {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("description") private String description;
    @JsonProperty("is_credit") private Boolean isCredit;
    @JsonProperty("expense_date") private String expenseDate;
    @JsonProperty("vendor_payee") private String vendorPayee;
    @JsonProperty("reference_number") private String referenceNumber;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("next_partial_payment_due_date") private String nextPartialPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("expected_credit_date") private String expectedCreditDate;
    @JsonProperty("credit_status") private CreditStatusReference creditStatus;
    @JsonProperty("credit_notes") private String creditNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("tagged_users") private List<UserReference> taggedUsers;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event") private EventReference event;
    @JsonProperty("event_misc_expense_credit_created_timestamp") private String eventMiscExpenseCreditCreatedTimestamp;
    @JsonProperty("event_misc_expense_credit_last_update_timestamp") private String eventMiscExpenseCreditLastUpdateTimestamp;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Boolean getIsCredit() { return isCredit; }

    /** Can be null. */
    public String getExpenseDate() { return expenseDate; }

    /** Can be null. */
    public String getVendorPayee() { return vendorPayee; }

    /** Can be null. */
    public String getReferenceNumber() { return referenceNumber; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    /** Can be null. */
    public String getNotes() { return notes; }

    /** Can be null. */
    public String getPaymentDueDate() { return paymentDueDate; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

    /** Can be null. */
    public String getNextPaymentDueDate() { return nextPaymentDueDate; }

    /** Can be null. */
    public String getNextPartialPaymentDueDate() { return nextPartialPaymentDueDate; }

    /** Can be null. */
    public String getPaymentNotes() { return paymentNotes; }

    /** Can be null. */
    public String getExpectedCreditDate() { return expectedCreditDate; }

    /** Can be null. */
    public CreditStatusReference getCreditStatus() { return creditStatus; }

    /** Can be null. */
    public String getCreditNotes() { return creditNotes; }

    /** Can be null. */
    public ScopedAttachment getInvoiceAttachment() { return invoiceAttachment; }

    /** Can be null. */
    public List<UserReference> getTaggedUsers() { return taggedUsers; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public EventReference getEvent() { return event; }

    public String getEventMiscExpenseCreditCreatedTimestamp() { return eventMiscExpenseCreditCreatedTimestamp; }

    public String getEventMiscExpenseCreditLastUpdateTimestamp() { return eventMiscExpenseCreditLastUpdateTimestamp; }

    /** Can be null. */
    public String getIntegrationMetadataField1() { return integrationMetadataField1; }

    /** Can be null. */
    public String getIntegrationMetadataField2() { return integrationMetadataField2; }

    /** Can be null. */
    public String getIntegrationMetadataField3() { return integrationMetadataField3; }

    /** Can be null. */
    public String getIntegrationMetadataField4() { return integrationMetadataField4; }

    /** Can be null. */
    public String getIntegrationMetadataField5() { return integrationMetadataField5; }

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
