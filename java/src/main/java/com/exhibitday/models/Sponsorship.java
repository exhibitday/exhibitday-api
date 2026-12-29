// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Sponsorship record. */
public final class Sponsorship {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("name") private String name;
    @JsonProperty("acquisition_status_id") private Integer acquisitionStatusId;
    @JsonProperty("acquisition_status") private String acquisitionStatus;
    @JsonProperty("acquire_by_date") private String acquireByDate;
    @JsonProperty("acquired_date") private String acquiredDate;
    @JsonProperty("agreement_confirmation_number") private String agreementConfirmationNumber;
    @JsonProperty("organizer_provider") private String organizerProvider;
    @JsonProperty("contact_name") private String contactName;
    @JsonProperty("contact_email") private String contactEmail;
    @JsonProperty("contact_phone") private String contactPhone;
    @JsonProperty("portal_url") private String portalUrl;
    @JsonProperty("benefits_inclusions") private String benefitsInclusions;
    @JsonProperty("coverage_placement_details") private String coveragePlacementDetails;
    @JsonProperty("conditions_restrictions") private String conditionsRestrictions;
    @JsonProperty("materials_contributions_required") private String materialsContributionsRequired;
    @JsonProperty("submission_delivery_instructions") private String submissionDeliveryInstructions;
    @JsonProperty("key_dates_deadlines") private String keyDatesDeadlines;
    @JsonProperty("benefits_received_outstanding") private String benefitsReceivedOutstanding;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getAcquisitionStatusId() { return acquisitionStatusId; }

    /** Can be null. */
    public String getAcquisitionStatus() { return acquisitionStatus; }

    /** Can be null. */
    public String getAcquireByDate() { return acquireByDate; }

    /** Can be null. */
    public String getAcquiredDate() { return acquiredDate; }

    /** Can be null. */
    public String getAgreementConfirmationNumber() { return agreementConfirmationNumber; }

    /** Can be null. */
    public String getOrganizerProvider() { return organizerProvider; }

    /** Can be null. */
    public String getContactName() { return contactName; }

    /** Can be null. */
    public String getContactEmail() { return contactEmail; }

    /** Can be null. */
    public String getContactPhone() { return contactPhone; }

    /** Can be null. */
    public String getPortalUrl() { return portalUrl; }

    /** Can be null. */
    public String getBenefitsInclusions() { return benefitsInclusions; }

    /** Can be null. */
    public String getCoveragePlacementDetails() { return coveragePlacementDetails; }

    /** Can be null. */
    public String getConditionsRestrictions() { return conditionsRestrictions; }

    /** Can be null. */
    public String getMaterialsContributionsRequired() { return materialsContributionsRequired; }

    /** Can be null. */
    public String getSubmissionDeliveryInstructions() { return submissionDeliveryInstructions; }

    /** Can be null. */
    public String getKeyDatesDeadlines() { return keyDatesDeadlines; }

    /** Can be null. */
    public String getBenefitsReceivedOutstanding() { return benefitsReceivedOutstanding; }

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
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
