// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Giveaway record. */
public final class Giveaway {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("name") private String name;
    @JsonProperty("item_source_id") private Integer itemSourceId;
    @JsonProperty("acquisition_status_id") private Integer acquisitionStatusId;
    @JsonProperty("acquire_by_date") private String acquireByDate;
    @JsonProperty("supplier_source") private String supplierSource;
    @JsonProperty("contact_name") private String contactName;
    @JsonProperty("contact_email") private String contactEmail;
    @JsonProperty("contact_phone") private String contactPhone;
    @JsonProperty("product_order_url") private String productOrderUrl;
    @JsonProperty("acquired_date") private String acquiredDate;
    @JsonProperty("order_reference_number") private String orderReferenceNumber;
    @JsonProperty("planned_quantity") private String plannedQuantity;
    @JsonProperty("entry_method_id") private Integer entryMethodId;
    @JsonProperty("entry_rules_url") private String entryRulesUrl;
    @JsonProperty("selection_distribution_method_id") private Integer selectionDistributionMethodId;
    @JsonProperty("number_of_winners_recipients") private String numberOfWinnersRecipients;
    @JsonProperty("must_be_present_to_win") private Boolean mustBePresentToWin;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("notes") private String notes;
    @JsonProperty("item_package_details") private String itemPackageDetails;
    @JsonProperty("branding_customization") private String brandingCustomization;
    @JsonProperty("preparation_requirements") private String preparationRequirements;
    @JsonProperty("handling_storage_requirements") private String handlingStorageRequirements;
    @JsonProperty("intended_use_recipients") private String intendedUseRecipients;
    @JsonProperty("eligibility_restrictions") private String eligibilityRestrictions;
    @JsonProperty("fulfillment_instructions") private String fulfillmentInstructions;
    @JsonProperty("results_follow_up") private String resultsFollowUp;
    @JsonProperty("item_source") private String itemSource;
    @JsonProperty("acquisition_status") private String acquisitionStatus;
    @JsonProperty("entry_method") private String entryMethod;
    @JsonProperty("selection_distribution_method") private String selectionDistributionMethod;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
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

    /** Can be null. */
    public Integer getItemSourceId() { return itemSourceId; }

    /** Can be null. */
    public Integer getAcquisitionStatusId() { return acquisitionStatusId; }

    /** Can be null. */
    public String getAcquireByDate() { return acquireByDate; }

    /** Can be null. */
    public String getSupplierSource() { return supplierSource; }

    /** Can be null. */
    public String getContactName() { return contactName; }

    /** Can be null. */
    public String getContactEmail() { return contactEmail; }

    /** Can be null. */
    public String getContactPhone() { return contactPhone; }

    /** Can be null. */
    public String getProductOrderUrl() { return productOrderUrl; }

    /** Can be null. */
    public String getAcquiredDate() { return acquiredDate; }

    /** Can be null. */
    public String getOrderReferenceNumber() { return orderReferenceNumber; }

    /** Can be null. */
    public String getPlannedQuantity() { return plannedQuantity; }

    /** Can be null. */
    public Integer getEntryMethodId() { return entryMethodId; }

    /** Can be null. */
    public String getEntryRulesUrl() { return entryRulesUrl; }

    /** Can be null. */
    public Integer getSelectionDistributionMethodId() { return selectionDistributionMethodId; }

    /** Can be null. */
    public String getNumberOfWinnersRecipients() { return numberOfWinnersRecipients; }

    /** Can be null. */
    public Boolean getMustBePresentToWin() { return mustBePresentToWin; }

    public Integer getPaymentStatusId() { return paymentStatusId; }

    /** Can be null. */
    public String getPaymentDueDate() { return paymentDueDate; }

    /** Can be null. */
    public String getNextPaymentDueDate() { return nextPaymentDueDate; }

    /** Can be null. */
    public String getPaymentNotes() { return paymentNotes; }

    /** Can be null. */
    public ScopedAttachment getInvoiceAttachment() { return invoiceAttachment; }

    /** Can be null. */
    public String getNotes() { return notes; }

    /** Can be null. */
    public String getItemPackageDetails() { return itemPackageDetails; }

    /** Can be null. */
    public String getBrandingCustomization() { return brandingCustomization; }

    /** Can be null. */
    public String getPreparationRequirements() { return preparationRequirements; }

    /** Can be null. */
    public String getHandlingStorageRequirements() { return handlingStorageRequirements; }

    /** Can be null. */
    public String getIntendedUseRecipients() { return intendedUseRecipients; }

    /** Can be null. */
    public String getEligibilityRestrictions() { return eligibilityRestrictions; }

    /** Can be null. */
    public String getFulfillmentInstructions() { return fulfillmentInstructions; }

    /** Can be null. */
    public String getResultsFollowUp() { return resultsFollowUp; }

    /** Can be null. */
    public String getItemSource() { return itemSource; }

    /** Can be null. */
    public String getAcquisitionStatus() { return acquisitionStatus; }

    /** Can be null. */
    public String getEntryMethod() { return entryMethod; }

    /** Can be null. */
    public String getSelectionDistributionMethod() { return selectionDistributionMethod; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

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
