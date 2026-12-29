// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Shipment record. */
public final class Shipment {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("carrier") private String carrier;
    @JsonProperty("tracking_url") private String trackingUrl;
    @JsonProperty("shipment_status") private String shipmentStatus;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("dimensions_unit") private String dimensionsUnit;
    @JsonProperty("weight_unit") private String weightUnit;
    @JsonProperty("components") private List<ShipmentComponent> components;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("name") private String name;
    @JsonProperty("tracking_number") private String trackingNumber;
    @JsonProperty("carrier_id") private Integer carrierId;
    @JsonProperty("other_carrier_name") private String otherCarrierName;
    @JsonProperty("pickup_date") private String pickupDate;
    @JsonProperty("delivery_date") private String deliveryDate;
    @JsonProperty("pickup_location") private String pickupLocation;
    @JsonProperty("delivery_location") private String deliveryLocation;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("shipment_status_id") private Integer shipmentStatusId;
    @JsonProperty("service_level") private String serviceLevel;
    @JsonProperty("shipment_reference_number") private String shipmentReferenceNumber;
    @JsonProperty("pickup_contact_name") private String pickupContactName;
    @JsonProperty("pickup_contact_email") private String pickupContactEmail;
    @JsonProperty("pickup_contact_phone") private String pickupContactPhone;
    @JsonProperty("pickup_instructions") private String pickupInstructions;
    @JsonProperty("delivery_contact_name") private String deliveryContactName;
    @JsonProperty("delivery_contact_email") private String deliveryContactEmail;
    @JsonProperty("delivery_contact_phone") private String deliveryContactPhone;
    @JsonProperty("delivery_instructions") private String deliveryInstructions;
    @JsonProperty("packing_handling_requirements") private String packingHandlingRequirements;
    @JsonProperty("received_by") private String receivedBy;
    @JsonProperty("delivery_exception_notes") private String deliveryExceptionNotes;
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
    public String getCarrier() { return carrier; }

    /** Can be null. */
    public String getTrackingUrl() { return trackingUrl; }

    /** Can be null. */
    public String getShipmentStatus() { return shipmentStatus; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

    /** Can be null. */
    public String getDimensionsUnit() { return dimensionsUnit; }

    /** Can be null. */
    public String getWeightUnit() { return weightUnit; }

    /** Can be null. */
    public List<ShipmentComponent> getComponents() { return components; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getTrackingNumber() { return trackingNumber; }

    /** Can be null. */
    public Integer getCarrierId() { return carrierId; }

    /** Can be null. */
    public String getOtherCarrierName() { return otherCarrierName; }

    /** Can be null. */
    public String getPickupDate() { return pickupDate; }

    /** Can be null. */
    public String getDeliveryDate() { return deliveryDate; }

    /** Can be null. */
    public String getPickupLocation() { return pickupLocation; }

    /** Can be null. */
    public String getDeliveryLocation() { return deliveryLocation; }

    /** Can be null. */
    public String getNotes() { return notes; }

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
    public Integer getShipmentStatusId() { return shipmentStatusId; }

    /** Can be null. */
    public String getServiceLevel() { return serviceLevel; }

    /** Can be null. */
    public String getShipmentReferenceNumber() { return shipmentReferenceNumber; }

    /** Can be null. */
    public String getPickupContactName() { return pickupContactName; }

    /** Can be null. */
    public String getPickupContactEmail() { return pickupContactEmail; }

    /** Can be null. */
    public String getPickupContactPhone() { return pickupContactPhone; }

    /** Can be null. */
    public String getPickupInstructions() { return pickupInstructions; }

    /** Can be null. */
    public String getDeliveryContactName() { return deliveryContactName; }

    /** Can be null. */
    public String getDeliveryContactEmail() { return deliveryContactEmail; }

    /** Can be null. */
    public String getDeliveryContactPhone() { return deliveryContactPhone; }

    /** Can be null. */
    public String getDeliveryInstructions() { return deliveryInstructions; }

    /** Can be null. */
    public String getPackingHandlingRequirements() { return packingHandlingRequirements; }

    /** Can be null. */
    public String getReceivedBy() { return receivedBy; }

    /** Can be null. */
    public String getDeliveryExceptionNotes() { return deliveryExceptionNotes; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
