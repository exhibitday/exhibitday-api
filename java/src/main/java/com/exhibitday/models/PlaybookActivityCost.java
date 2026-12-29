// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookActivityCost record. */
public final class PlaybookActivityCost {
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("playbook_activity_id") private Long playbookActivityId;
    @JsonProperty("description") private String description;
    @JsonProperty("vendor_payee") private String vendorPayee;
    @JsonProperty("reference_number") private String referenceNumber;
    @JsonProperty("expense_date") private String expenseDate;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    public Long getPlaybookActivityId() { return playbookActivityId; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public String getVendorPayee() { return vendorPayee; }

    /** Can be null. */
    public String getReferenceNumber() { return referenceNumber; }

    /** Can be null. */
    public String getExpenseDate() { return expenseDate; }

    /** Can be null. */
    public String getNotes() { return notes; }

    public Integer getPaymentStatusId() { return paymentStatusId; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

    /** Can be null. */
    public String getPaymentDueDate() { return paymentDueDate; }

    /** Can be null. */
    public String getNextPaymentDueDate() { return nextPaymentDueDate; }

    /** Can be null. */
    public String getPaymentNotes() { return paymentNotes; }

    /** Can be null. */
    public ScopedAttachment getInvoiceAttachment() { return invoiceAttachment; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
