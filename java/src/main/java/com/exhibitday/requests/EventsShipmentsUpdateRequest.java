// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.shipments.update. */
public final class EventsShipmentsUpdateRequest extends RequestValues {
    /** Required. The ID of the Shipment. */
    public EventsShipmentsUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsShipmentsUpdateRequest id(long value) { put("id", value); return this; }

    /** A name describing what is being sent. */
    public EventsShipmentsUpdateRequest name(String value) { put("name", value); return this; }

    /** The carrier's tracking number for the Shipment. */
    public EventsShipmentsUpdateRequest trackingNumber(String value) { put("tracking_number", value); return this; }

    /** The carrier handling the Shipment. */
    public EventsShipmentsUpdateRequest carrierId(Long value) { put("carrier_id", value); return this; }

    public EventsShipmentsUpdateRequest carrierId(long value) { put("carrier_id", value); return this; }

    /** The carrier's name when carrier_id is Other (1). */
    public EventsShipmentsUpdateRequest otherCarrierName(String value) { put("other_carrier_name", value); return this; }

    /** The planned or recorded pickup date. */
    public EventsShipmentsUpdateRequest pickupDate(String value) { put("pickup_date", value); return this; }

    /** The planned or recorded delivery date. */
    public EventsShipmentsUpdateRequest deliveryDate(String value) { put("delivery_date", value); return this; }

    /** Where the Shipment will be picked up. */
    public EventsShipmentsUpdateRequest pickupLocation(String value) { put("pickup_location", value); return this; }

    /** Where the Shipment should be delivered. */
    public EventsShipmentsUpdateRequest deliveryLocation(String value) { put("delivery_location", value); return this; }

    /** General notes about this Shipment. */
    public EventsShipmentsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The Shipment's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsShipmentsUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsShipmentsUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The Shipment payment due date. */
    public EventsShipmentsUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsShipmentsUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsShipmentsUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the Shipment payment. */
    public EventsShipmentsUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The Shipment's current status. Omit or leave blank to keep it; null means Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status. */
    public EventsShipmentsUpdateRequest shipmentStatusId(Long value) { put("shipment_status_id", value); return this; }

    public EventsShipmentsUpdateRequest shipmentStatusId(long value) { put("shipment_status_id", value); return this; }

    /** The carrier service or delivery speed, such as overnight. */
    public EventsShipmentsUpdateRequest serviceLevel(String value) { put("service_level", value); return this; }

    /** Your reference number for the Shipment. */
    public EventsShipmentsUpdateRequest shipmentReferenceNumber(String value) { put("shipment_reference_number", value); return this; }

    /** The name of the person arranging pickup. */
    public EventsShipmentsUpdateRequest pickupContactName(String value) { put("pickup_contact_name", value); return this; }

    /** The pickup contact's email address. */
    public EventsShipmentsUpdateRequest pickupContactEmail(String value) { put("pickup_contact_email", value); return this; }

    /** The pickup contact's phone number. */
    public EventsShipmentsUpdateRequest pickupContactPhone(String value) { put("pickup_contact_phone", value); return this; }

    /** Instructions for collecting the Shipment. */
    public EventsShipmentsUpdateRequest pickupInstructions(String value) { put("pickup_instructions", value); return this; }

    /** The name of the person receiving delivery. */
    public EventsShipmentsUpdateRequest deliveryContactName(String value) { put("delivery_contact_name", value); return this; }

    /** The delivery contact's email address. */
    public EventsShipmentsUpdateRequest deliveryContactEmail(String value) { put("delivery_contact_email", value); return this; }

    /** The delivery contact's phone number. */
    public EventsShipmentsUpdateRequest deliveryContactPhone(String value) { put("delivery_contact_phone", value); return this; }

    /** Instructions for delivering the Shipment. */
    public EventsShipmentsUpdateRequest deliveryInstructions(String value) { put("delivery_instructions", value); return this; }

    /** Packing, handling, temperature, equipment or documentation requirements. */
    public EventsShipmentsUpdateRequest packingHandlingRequirements(String value) { put("packing_handling_requirements", value); return this; }

    /** The name of the person who received the Shipment. */
    public EventsShipmentsUpdateRequest receivedBy(String value) { put("received_by", value); return this; }

    /** Problems or exceptions to record about the delivery. */
    public EventsShipmentsUpdateRequest deliveryExceptionNotes(String value) { put("delivery_exception_notes", value); return this; }

    /** The complete list of Shipment Components: the individual packages or pieces that make up your shipment. */
    public EventsShipmentsUpdateRequest components(List<EventsShipmentsComponentsInputItem> value) { put("components", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsShipmentsUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsShipmentsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision from an earlier read of this Shipment. */
    public EventsShipmentsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsShipmentsUpdateRequest clear(String name) { put(name, null); return this; }
}
