// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.boothServices.update. */
public final class EventsBoothServicesUpdateRequest extends RequestValues {
    /** Required. The ID of the Booth Service. */
    public EventsBoothServicesUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsBoothServicesUpdateRequest id(long value) { put("id", value); return this; }

    /** The type of Booth Service. Choose an ID from this supported set that is also present in the current GET /v1/references/booth_service_types lookup; use that lookup for the current names. The selected type determines which service-detail object and members apply. Omit or leave blank to keep it; `null` cannot clear it. */
    public EventsBoothServicesUpdateRequest boothServiceTypeId(Long value) { put("booth_service_type_id", value); return this; }

    public EventsBoothServicesUpdateRequest boothServiceTypeId(long value) { put("booth_service_type_id", value); return this; }

    /** Whether the service still needs to be reserved. Omit or leave blank to keep it; null cannot clear it. Choosing Need to Reserve clears the order date and confirmation number. */
    public EventsBoothServicesUpdateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsBoothServicesUpdateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** A description of this service. */
    public EventsBoothServicesUpdateRequest description(String value) { put("description", value); return this; }

    /** Notes about this Booth Service. */
    public EventsBoothServicesUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The date by which this service should be reserved or ordered. */
    public EventsBoothServicesUpdateRequest reserveByDate(String value) { put("reserve_by_date", value); return this; }

    /** The date the service was ordered. */
    public EventsBoothServicesUpdateRequest orderDate(String value) { put("order_date", value); return this; }

    /** The order confirmation or reference number. */
    public EventsBoothServicesUpdateRequest orderConfirmationNumber(String value) { put("order_confirmation_number", value); return this; }

    /** The service vendor's name. */
    public EventsBoothServicesUpdateRequest vendorName(String value) { put("vendor_name", value); return this; }

    /** The vendor contact's name. */
    public EventsBoothServicesUpdateRequest vendorPointOfContact(String value) { put("vendor_point_of_contact", value); return this; }

    /** The vendor contact's phone number. */
    public EventsBoothServicesUpdateRequest vendorPhone(String value) { put("vendor_phone", value); return this; }

    /** The vendor contact's email address. */
    public EventsBoothServicesUpdateRequest vendorEmail(String value) { put("vendor_email", value); return this; }

    /** The vendor's website or portal link. */
    public EventsBoothServicesUpdateRequest vendorWebsiteUrl(String value) { put("vendor_website_url", value); return this; }

    /** The service's payment status. Omit or leave blank to keep it; null resets it to N/A. A status other than Partially Paid clears the next partial payment due date. */
    public EventsBoothServicesUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsBoothServicesUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The service payment due date. */
    public EventsBoothServicesUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsBoothServicesUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsBoothServicesUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the service payment. */
    public EventsBoothServicesUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** The service's audio video details. */
    public EventsBoothServicesUpdateRequest audioVideo(EventsBoothServicesAudioVideoInput value) { put("audio_video", value); return this; }

    /** The service's signage details. */
    public EventsBoothServicesUpdateRequest signage(EventsBoothServicesSignageInput value) { put("signage", value); return this; }

    /** The service's flooring details. */
    public EventsBoothServicesUpdateRequest flooring(EventsBoothServicesFlooringInput value) { put("flooring", value); return this; }

    /** The service's floral details. */
    public EventsBoothServicesUpdateRequest floral(EventsBoothServicesFloralInput value) { put("floral", value); return this; }

    /** The service's furniture details. */
    public EventsBoothServicesUpdateRequest furniture(EventsBoothServicesFurnitureInput value) { put("furniture", value); return this; }

    /** The service's lead retrieval details. */
    public EventsBoothServicesUpdateRequest leadRetrieval(EventsBoothServicesLeadRetrievalInput value) { put("lead_retrieval", value); return this; }

    /** The service's utility details. */
    public EventsBoothServicesUpdateRequest utility(EventsBoothServicesUtilityInput value) { put("utility", value); return this; }

    /** The service's material handling details. */
    public EventsBoothServicesUpdateRequest materialHandling(EventsBoothServicesMaterialHandlingInput value) { put("material_handling", value); return this; }

    /** The service's labor details. */
    public EventsBoothServicesUpdateRequest labor(EventsBoothServicesLaborInput value) { put("labor", value); return this; }

    /** The service's meeting space details. */
    public EventsBoothServicesUpdateRequest meetingSpace(EventsBoothServicesMeetingSpaceInput value) { put("meeting_space", value); return this; }

    /** The service's catering details. */
    public EventsBoothServicesUpdateRequest catering(EventsBoothServicesCateringInput value) { put("catering", value); return this; }

    /** The service's booth structure details. */
    public EventsBoothServicesUpdateRequest boothStructure(EventsBoothServicesBoothStructureInput value) { put("booth_structure", value); return this; }

    /** The service's media details. */
    public EventsBoothServicesUpdateRequest media(EventsBoothServicesMediaInput value) { put("media", value); return this; }

    /** The service's refrigeration details. */
    public EventsBoothServicesUpdateRequest refrigeration(EventsBoothServicesRefrigerationInput value) { put("refrigeration", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsBoothServicesUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsBoothServicesUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision from an earlier read of this Booth Service. */
    public EventsBoothServicesUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesUpdateRequest clear(String name) { put(name, null); return this; }
}
