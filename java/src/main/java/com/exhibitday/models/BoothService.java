// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** BoothService record. */
public final class BoothService {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("booth_service_type_id") private Integer boothServiceTypeId;
    @JsonProperty("booth_service_type") private String boothServiceType;
    @JsonProperty("acquisition_status_id") private Integer acquisitionStatusId;
    @JsonProperty("acquisition_status") private String acquisitionStatus;
    @JsonProperty("description") private String description;
    @JsonProperty("notes") private String notes;
    @JsonProperty("reserve_by_date") private String reserveByDate;
    @JsonProperty("order_date") private String orderDate;
    @JsonProperty("order_confirmation_number") private String orderConfirmationNumber;
    @JsonProperty("vendor_name") private String vendorName;
    @JsonProperty("vendor_point_of_contact") private String vendorPointOfContact;
    @JsonProperty("vendor_phone") private String vendorPhone;
    @JsonProperty("vendor_email") private String vendorEmail;
    @JsonProperty("vendor_website_url") private String vendorWebsiteUrl;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("audio_video") private BoothServiceAudioVideoFields audioVideo;
    @JsonProperty("signage") private BoothServiceSignageFields signage;
    @JsonProperty("flooring") private BoothServiceFlooringFields flooring;
    @JsonProperty("floral") private BoothServiceFloralFields floral;
    @JsonProperty("furniture") private BoothServiceFurnitureFields furniture;
    @JsonProperty("lead_retrieval") private BoothServiceLeadRetrievalFields leadRetrieval;
    @JsonProperty("utility") private BoothServiceUtilityFields utility;
    @JsonProperty("material_handling") private BoothServiceMaterialHandlingFields materialHandling;
    @JsonProperty("labor") private BoothServiceLaborFields labor;
    @JsonProperty("meeting_space") private BoothServiceMeetingSpaceFields meetingSpace;
    @JsonProperty("catering") private BoothServiceCateringFields catering;
    @JsonProperty("booth_structure") private BoothServiceBoothStructureFields boothStructure;
    @JsonProperty("media") private BoothServiceMediaFields media;
    @JsonProperty("refrigeration") private BoothServiceRefrigerationFields refrigeration;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    public Integer getBoothServiceTypeId() { return boothServiceTypeId; }

    /** Can be null. */
    public String getBoothServiceType() { return boothServiceType; }

    public Integer getAcquisitionStatusId() { return acquisitionStatusId; }

    /** Can be null. */
    public String getAcquisitionStatus() { return acquisitionStatus; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public String getNotes() { return notes; }

    /** Can be null. */
    public String getReserveByDate() { return reserveByDate; }

    /** Can be null. */
    public String getOrderDate() { return orderDate; }

    /** Can be null. */
    public String getOrderConfirmationNumber() { return orderConfirmationNumber; }

    /** Can be null. */
    public String getVendorName() { return vendorName; }

    /** Can be null. */
    public String getVendorPointOfContact() { return vendorPointOfContact; }

    /** Can be null. */
    public String getVendorPhone() { return vendorPhone; }

    /** Can be null. */
    public String getVendorEmail() { return vendorEmail; }

    /** Can be null. */
    public String getVendorWebsiteUrl() { return vendorWebsiteUrl; }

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

    /** Can be null. */
    public BoothServiceAudioVideoFields getAudioVideo() { return audioVideo; }

    /** Can be null. */
    public BoothServiceSignageFields getSignage() { return signage; }

    /** Can be null. */
    public BoothServiceFlooringFields getFlooring() { return flooring; }

    /** Can be null. */
    public BoothServiceFloralFields getFloral() { return floral; }

    /** Can be null. */
    public BoothServiceFurnitureFields getFurniture() { return furniture; }

    /** Can be null. */
    public BoothServiceLeadRetrievalFields getLeadRetrieval() { return leadRetrieval; }

    /** Can be null. */
    public BoothServiceUtilityFields getUtility() { return utility; }

    /** Can be null. */
    public BoothServiceMaterialHandlingFields getMaterialHandling() { return materialHandling; }

    /** Can be null. */
    public BoothServiceLaborFields getLabor() { return labor; }

    /** Can be null. */
    public BoothServiceMeetingSpaceFields getMeetingSpace() { return meetingSpace; }

    /** Can be null. */
    public BoothServiceCateringFields getCatering() { return catering; }

    /** Can be null. */
    public BoothServiceBoothStructureFields getBoothStructure() { return boothStructure; }

    /** Can be null. */
    public BoothServiceMediaFields getMedia() { return media; }

    /** Can be null. */
    public BoothServiceRefrigerationFields getRefrigeration() { return refrigeration; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
