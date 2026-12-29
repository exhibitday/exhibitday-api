// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** EventMiscExpenseCreditReference record. */
public final class EventMiscExpenseCreditReference {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("description") private String description;
    @JsonProperty("is_credit") private Boolean isCredit;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("next_partial_payment_due_date") private String nextPartialPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("event_misc_expense_credit_created_timestamp") private String eventMiscExpenseCreditCreatedTimestamp;
    @JsonProperty("event_misc_expense_credit_last_update_timestamp") private String eventMiscExpenseCreditLastUpdateTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Boolean getIsCredit() { return isCredit; }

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
    public ScopedAttachment getInvoiceAttachment() { return invoiceAttachment; }

    public String getEventMiscExpenseCreditCreatedTimestamp() { return eventMiscExpenseCreditCreatedTimestamp; }

    public String getEventMiscExpenseCreditLastUpdateTimestamp() { return eventMiscExpenseCreditLastUpdateTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
