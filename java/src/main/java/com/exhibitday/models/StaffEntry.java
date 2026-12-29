// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** StaffEntry record. */
public final class StaffEntry {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("attendee") private UserReference attendee;
    @JsonProperty("attendee_role_id") private Integer attendeeRoleId;
    @JsonProperty("attendee_role") private String attendeeRole;
    @JsonProperty("attendance_format_id") private Integer attendanceFormatId;
    @JsonProperty("attendance_format") private String attendanceFormat;
    @JsonProperty("registration_type") private String registrationType;
    @JsonProperty("registration_confirmation_number") private String registrationConfirmationNumber;
    @JsonProperty("registration_url") private String registrationUrl;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("created_by") private UserReference createdBy;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public UserReference getAttendee() { return attendee; }

    public Integer getAttendeeRoleId() { return attendeeRoleId; }

    /** Can be null. */
    public String getAttendeeRole() { return attendeeRole; }

    /** Can be null. */
    public Integer getAttendanceFormatId() { return attendanceFormatId; }

    /** Can be null. */
    public String getAttendanceFormat() { return attendanceFormat; }

    /** Can be null. */
    public String getRegistrationType() { return registrationType; }

    /** Can be null. */
    public String getRegistrationConfirmationNumber() { return registrationConfirmationNumber; }

    /** Can be null. */
    public String getRegistrationUrl() { return registrationUrl; }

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

    /** Can be null. */
    public UserReference getCreatedBy() { return createdBy; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
