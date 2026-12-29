// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** TravelReservation record. */
public final class TravelReservation {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("reservation_type_id") private Integer reservationTypeId;
    @JsonProperty("booking_status_id") private Integer bookingStatusId;
    @JsonProperty("book_by_date") private String bookByDate;
    @JsonProperty("date_booked") private String dateBooked;
    @JsonProperty("booking_url") private String bookingUrl;
    @JsonProperty("cancellation_instructions") private String cancellationInstructions;
    @JsonProperty("vehicle_drop_off_location") private String vehicleDropOffLocation;
    @JsonProperty("reservation_number") private String reservationNumber;
    @JsonProperty("origin_vendor_name") private String originVendorName;
    @JsonProperty("origin_flight_number") private String originFlightNumber;
    @JsonProperty("origin_reservation_item_info") private String originReservationItemInfo;
    @JsonProperty("origin_checkin_location") private String originCheckinLocation;
    @JsonProperty("origin_checkin_date") private String originCheckinDate;
    @JsonProperty("origin_checkin_time") private String originCheckinTime;
    @JsonProperty("origin_reservation_details") private String originReservationDetails;
    @JsonProperty("origin_destination_location") private String originDestinationLocation;
    @JsonProperty("origin_destination_date") private String originDestinationDate;
    @JsonProperty("origin_destination_time") private String originDestinationTime;
    @JsonProperty("origin_reservation_final_details") private String originReservationFinalDetails;
    @JsonProperty("return_vendor_name") private String returnVendorName;
    @JsonProperty("return_flight_number") private String returnFlightNumber;
    @JsonProperty("return_reservation_item_info") private String returnReservationItemInfo;
    @JsonProperty("return_checkin_location") private String returnCheckinLocation;
    @JsonProperty("return_checkin_date") private String returnCheckinDate;
    @JsonProperty("return_checkin_time") private String returnCheckinTime;
    @JsonProperty("return_reservation_details") private String returnReservationDetails;
    @JsonProperty("return_destination_location") private String returnDestinationLocation;
    @JsonProperty("return_destination_date") private String returnDestinationDate;
    @JsonProperty("return_destination_time") private String returnDestinationTime;
    @JsonProperty("return_reservation_final_details") private String returnReservationFinalDetails;
    @JsonProperty("origin_vendor_address") private String originVendorAddress;
    @JsonProperty("notes") private String notes;
    @JsonProperty("payment_status_id") private Integer paymentStatusId;
    @JsonProperty("payment_due_date") private String paymentDueDate;
    @JsonProperty("next_payment_due_date") private String nextPaymentDueDate;
    @JsonProperty("payment_notes") private String paymentNotes;
    @JsonProperty("invoice_attachment") private ScopedAttachment invoiceAttachment;
    @JsonProperty("reservation_type") private String reservationType;
    @JsonProperty("reservation_group") private String reservationGroup;
    @JsonProperty("booking_status") private String bookingStatus;
    @JsonProperty("payment_status") private PaymentStatusReference paymentStatus;
    @JsonProperty("cost") private Cost cost;
    @JsonProperty("tagged_users") private List<UserReference> taggedUsers;
    @JsonProperty("created_by") private UserReference createdBy;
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
    public Integer getReservationTypeId() { return reservationTypeId; }

    /** Can be null. */
    public Integer getBookingStatusId() { return bookingStatusId; }

    /** Can be null. */
    public String getBookByDate() { return bookByDate; }

    /** Can be null. */
    public String getDateBooked() { return dateBooked; }

    /** Can be null. */
    public String getBookingUrl() { return bookingUrl; }

    /** Can be null. */
    public String getCancellationInstructions() { return cancellationInstructions; }

    /** Can be null. */
    public String getVehicleDropOffLocation() { return vehicleDropOffLocation; }

    /** Can be null. */
    public String getReservationNumber() { return reservationNumber; }

    /** Can be null. */
    public String getOriginVendorName() { return originVendorName; }

    /** Can be null. */
    public String getOriginFlightNumber() { return originFlightNumber; }

    /** Can be null. */
    public String getOriginReservationItemInfo() { return originReservationItemInfo; }

    /** Can be null. */
    public String getOriginCheckinLocation() { return originCheckinLocation; }

    /** Can be null. */
    public String getOriginCheckinDate() { return originCheckinDate; }

    /** Can be null. */
    public String getOriginCheckinTime() { return originCheckinTime; }

    /** Can be null. */
    public String getOriginReservationDetails() { return originReservationDetails; }

    /** Can be null. */
    public String getOriginDestinationLocation() { return originDestinationLocation; }

    /** Can be null. */
    public String getOriginDestinationDate() { return originDestinationDate; }

    /** Can be null. */
    public String getOriginDestinationTime() { return originDestinationTime; }

    /** Can be null. */
    public String getOriginReservationFinalDetails() { return originReservationFinalDetails; }

    /** Can be null. */
    public String getReturnVendorName() { return returnVendorName; }

    /** Can be null. */
    public String getReturnFlightNumber() { return returnFlightNumber; }

    /** Can be null. */
    public String getReturnReservationItemInfo() { return returnReservationItemInfo; }

    /** Can be null. */
    public String getReturnCheckinLocation() { return returnCheckinLocation; }

    /** Can be null. */
    public String getReturnCheckinDate() { return returnCheckinDate; }

    /** Can be null. */
    public String getReturnCheckinTime() { return returnCheckinTime; }

    /** Can be null. */
    public String getReturnReservationDetails() { return returnReservationDetails; }

    /** Can be null. */
    public String getReturnDestinationLocation() { return returnDestinationLocation; }

    /** Can be null. */
    public String getReturnDestinationDate() { return returnDestinationDate; }

    /** Can be null. */
    public String getReturnDestinationTime() { return returnDestinationTime; }

    /** Can be null. */
    public String getReturnReservationFinalDetails() { return returnReservationFinalDetails; }

    /** Can be null. */
    public String getOriginVendorAddress() { return originVendorAddress; }

    /** Can be null. */
    public String getNotes() { return notes; }

    /** Can be null. */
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
    public String getReservationType() { return reservationType; }

    /** Can be null. */
    public String getReservationGroup() { return reservationGroup; }

    /** Can be null. */
    public String getBookingStatus() { return bookingStatus; }

    /** Can be null. */
    public PaymentStatusReference getPaymentStatus() { return paymentStatus; }

    /** Can be null. */
    public Cost getCost() { return cost; }

    /** Can be null. */
    public List<UserReference> getTaggedUsers() { return taggedUsers; }

    /** Can be null. */
    public UserReference getCreatedBy() { return createdBy; }

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
