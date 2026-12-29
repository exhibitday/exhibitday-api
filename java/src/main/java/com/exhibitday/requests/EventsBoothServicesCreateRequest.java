// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.boothServices.create. */
public final class EventsBoothServicesCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsBoothServicesCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsBoothServicesCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Required when adding a service. */
    public EventsBoothServicesCreateRequest boothServiceTypeId(Long value) { put("booth_service_type_id", value); return this; }

    public EventsBoothServicesCreateRequest boothServiceTypeId(long value) { put("booth_service_type_id", value); return this; }

    /** Required. Whether the service still needs to be reserved. Required when adding a service; blank or null is refused as missing. Order date and confirmation number apply only to Already Reserved. */
    public EventsBoothServicesCreateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsBoothServicesCreateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** A description of this service. */
    public EventsBoothServicesCreateRequest description(String value) { put("description", value); return this; }

    /** Notes about this Booth Service. */
    public EventsBoothServicesCreateRequest notes(String value) { put("notes", value); return this; }

    /** The date by which this service should be reserved or ordered. */
    public EventsBoothServicesCreateRequest reserveByDate(String value) { put("reserve_by_date", value); return this; }

    /** The date the service was ordered. */
    public EventsBoothServicesCreateRequest orderDate(String value) { put("order_date", value); return this; }

    /** The order confirmation or reference number. */
    public EventsBoothServicesCreateRequest orderConfirmationNumber(String value) { put("order_confirmation_number", value); return this; }

    /** The service vendor's name. */
    public EventsBoothServicesCreateRequest vendorName(String value) { put("vendor_name", value); return this; }

    /** The vendor contact's name. */
    public EventsBoothServicesCreateRequest vendorPointOfContact(String value) { put("vendor_point_of_contact", value); return this; }

    /** The vendor contact's phone number. */
    public EventsBoothServicesCreateRequest vendorPhone(String value) { put("vendor_phone", value); return this; }

    /** The vendor contact's email address. */
    public EventsBoothServicesCreateRequest vendorEmail(String value) { put("vendor_email", value); return this; }

    /** The vendor's website or portal link. */
    public EventsBoothServicesCreateRequest vendorWebsiteUrl(String value) { put("vendor_website_url", value); return this; }

    /** The service's payment status. Omit for N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsBoothServicesCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsBoothServicesCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The service payment due date. */
    public EventsBoothServicesCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsBoothServicesCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsBoothServicesCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the service payment. */
    public EventsBoothServicesCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The service's audio video details. */
    public EventsBoothServicesCreateRequest audioVideo(EventsBoothServicesAudioVideoInput value) { put("audio_video", value); return this; }

    /** The service's signage details. */
    public EventsBoothServicesCreateRequest signage(EventsBoothServicesSignageInput value) { put("signage", value); return this; }

    /** The service's flooring details. */
    public EventsBoothServicesCreateRequest flooring(EventsBoothServicesFlooringInput value) { put("flooring", value); return this; }

    /** The service's floral details. */
    public EventsBoothServicesCreateRequest floral(EventsBoothServicesFloralInput value) { put("floral", value); return this; }

    /** The service's furniture details. */
    public EventsBoothServicesCreateRequest furniture(EventsBoothServicesFurnitureInput value) { put("furniture", value); return this; }

    /** The service's lead retrieval details. */
    public EventsBoothServicesCreateRequest leadRetrieval(EventsBoothServicesLeadRetrievalInput value) { put("lead_retrieval", value); return this; }

    /** The service's utility details. */
    public EventsBoothServicesCreateRequest utility(EventsBoothServicesUtilityInput value) { put("utility", value); return this; }

    /** The service's material handling details. */
    public EventsBoothServicesCreateRequest materialHandling(EventsBoothServicesMaterialHandlingInput value) { put("material_handling", value); return this; }

    /** The service's labor details. */
    public EventsBoothServicesCreateRequest labor(EventsBoothServicesLaborInput value) { put("labor", value); return this; }

    /** The service's meeting space details. */
    public EventsBoothServicesCreateRequest meetingSpace(EventsBoothServicesMeetingSpaceInput value) { put("meeting_space", value); return this; }

    /** The service's catering details. */
    public EventsBoothServicesCreateRequest catering(EventsBoothServicesCateringInput value) { put("catering", value); return this; }

    /** The service's booth structure details. */
    public EventsBoothServicesCreateRequest boothStructure(EventsBoothServicesBoothStructureInput value) { put("booth_structure", value); return this; }

    /** The service's media details. */
    public EventsBoothServicesCreateRequest media(EventsBoothServicesMediaInput value) { put("media", value); return this; }

    /** The service's refrigeration details. */
    public EventsBoothServicesCreateRequest refrigeration(EventsBoothServicesRefrigerationInput value) { put("refrigeration", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsBoothServicesCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsBoothServicesCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesCreateRequest clear(String name) { put(name, null); return this; }
}
