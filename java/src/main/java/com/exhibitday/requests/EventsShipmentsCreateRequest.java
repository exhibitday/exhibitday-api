// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/** Values for events.shipments.create. */
public final class EventsShipmentsCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsShipmentsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsShipmentsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. A name describing what is being sent. */
    public EventsShipmentsCreateRequest name(String value) { put("name", value); return this; }

    /** The carrier's tracking number for the Shipment. */
    public EventsShipmentsCreateRequest trackingNumber(String value) { put("tracking_number", value); return this; }

    /** The carrier handling the Shipment. */
    public EventsShipmentsCreateRequest carrierId(Long value) { put("carrier_id", value); return this; }

    public EventsShipmentsCreateRequest carrierId(long value) { put("carrier_id", value); return this; }

    /** The carrier's name when carrier_id is Other (1). */
    public EventsShipmentsCreateRequest otherCarrierName(String value) { put("other_carrier_name", value); return this; }

    /** The planned or recorded pickup date. */
    public EventsShipmentsCreateRequest pickupDate(String value) { put("pickup_date", value); return this; }

    /** The planned or recorded delivery date. */
    public EventsShipmentsCreateRequest deliveryDate(String value) { put("delivery_date", value); return this; }

    /** Where the Shipment will be picked up. */
    public EventsShipmentsCreateRequest pickupLocation(String value) { put("pickup_location", value); return this; }

    /** Where the Shipment should be delivered. */
    public EventsShipmentsCreateRequest deliveryLocation(String value) { put("delivery_location", value); return this; }

    /** General notes about this Shipment. */
    public EventsShipmentsCreateRequest notes(String value) { put("notes", value); return this; }

    /** The Shipment's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsShipmentsCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsShipmentsCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The Shipment payment due date. */
    public EventsShipmentsCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsShipmentsCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsShipmentsCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the Shipment payment. */
    public EventsShipmentsCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The Shipment's current status. Omit or send null for Not Specified. Pickup/delivery dates, costs and tracking do not automatically change this status. */
    public EventsShipmentsCreateRequest shipmentStatusId(Long value) { put("shipment_status_id", value); return this; }

    public EventsShipmentsCreateRequest shipmentStatusId(long value) { put("shipment_status_id", value); return this; }

    /** The carrier service or delivery speed, such as overnight. */
    public EventsShipmentsCreateRequest serviceLevel(String value) { put("service_level", value); return this; }

    /** Your reference number for the Shipment. */
    public EventsShipmentsCreateRequest shipmentReferenceNumber(String value) { put("shipment_reference_number", value); return this; }

    /** The name of the person arranging pickup. */
    public EventsShipmentsCreateRequest pickupContactName(String value) { put("pickup_contact_name", value); return this; }

    /** The pickup contact's email address. */
    public EventsShipmentsCreateRequest pickupContactEmail(String value) { put("pickup_contact_email", value); return this; }

    /** The pickup contact's phone number. */
    public EventsShipmentsCreateRequest pickupContactPhone(String value) { put("pickup_contact_phone", value); return this; }

    /** Instructions for collecting the Shipment. */
    public EventsShipmentsCreateRequest pickupInstructions(String value) { put("pickup_instructions", value); return this; }

    /** The name of the person receiving delivery. */
    public EventsShipmentsCreateRequest deliveryContactName(String value) { put("delivery_contact_name", value); return this; }

    /** The delivery contact's email address. */
    public EventsShipmentsCreateRequest deliveryContactEmail(String value) { put("delivery_contact_email", value); return this; }

    /** The delivery contact's phone number. */
    public EventsShipmentsCreateRequest deliveryContactPhone(String value) { put("delivery_contact_phone", value); return this; }

    /** Instructions for delivering the Shipment. */
    public EventsShipmentsCreateRequest deliveryInstructions(String value) { put("delivery_instructions", value); return this; }

    /** Packing, handling, temperature, equipment or documentation requirements. */
    public EventsShipmentsCreateRequest packingHandlingRequirements(String value) { put("packing_handling_requirements", value); return this; }

    /** The name of the person who received the Shipment. */
    public EventsShipmentsCreateRequest receivedBy(String value) { put("received_by", value); return this; }

    /** Problems or exceptions to record about the delivery. */
    public EventsShipmentsCreateRequest deliveryExceptionNotes(String value) { put("delivery_exception_notes", value); return this; }

    /** The complete list of Shipment Components: the individual packages or pieces that make up your shipment. */
    public EventsShipmentsCreateRequest components(List<EventsShipmentsComponentsInputItem> value) { put("components", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsShipmentsCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsShipmentsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsShipmentsCreateRequest clear(String name) { put(name, null); return this; }
}
