// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.giveaways.create. */
public final class EventsGiveawaysCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsGiveawaysCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsGiveawaysCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. A name for the Giveaway, such as Welcome kits. */
    public EventsGiveawaysCreateRequest name(String value) { put("name", value); return this; }

    /** Where the giveaway items will come from. Omit to use From a Supplier / Vendor. See Choosing a source below for supplier fields and linked inventory. */
    public EventsGiveawaysCreateRequest itemSourceId(Long value) { put("item_source_id", value); return this; }

    public EventsGiveawaysCreateRequest itemSourceId(long value) { put("item_source_id", value); return this; }

    /** Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit for Need to Acquire. Null resets supplier items to Need to Acquire. Existing Inventory clears this status. */
    public EventsGiveawaysCreateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsGiveawaysCreateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** The deadline to purchase or secure the supplier items. */
    public EventsGiveawaysCreateRequest acquireByDate(String value) { put("acquire_by_date", value); return this; }

    /** The supplier or source of purchased items. */
    public EventsGiveawaysCreateRequest supplierSource(String value) { put("supplier_source", value); return this; }

    /** The supplier contact's name. */
    public EventsGiveawaysCreateRequest contactName(String value) { put("contact_name", value); return this; }

    /** The supplier contact's email address. */
    public EventsGiveawaysCreateRequest contactEmail(String value) { put("contact_email", value); return this; }

    /** The supplier contact's phone number. */
    public EventsGiveawaysCreateRequest contactPhone(String value) { put("contact_phone", value); return this; }

    /** A link to order the items or manage the purchase. */
    public EventsGiveawaysCreateRequest productOrderUrl(String value) { put("product_order_url", value); return this; }

    /** The date the supplier purchase or arrangement was confirmed. */
    public EventsGiveawaysCreateRequest acquiredDate(String value) { put("acquired_date", value); return this; }

    /** The supplier's order or reference number. */
    public EventsGiveawaysCreateRequest orderReferenceNumber(String value) { put("order_reference_number", value); return this; }

    /** How many items or packages you plan to use. */
    public EventsGiveawaysCreateRequest plannedQuantity(String value) { put("planned_quantity", value); return this; }

    /** What someone needs to do to enter or qualify. Omit or send null for Not Specified. */
    public EventsGiveawaysCreateRequest entryMethodId(Long value) { put("entry_method_id", value); return this; }

    public EventsGiveawaysCreateRequest entryMethodId(long value) { put("entry_method_id", value); return this; }

    /** A link to the giveaway's entry rules. */
    public EventsGiveawaysCreateRequest entryRulesUrl(String value) { put("entry_rules_url", value); return this; }

    /** How winners are chosen or the items are distributed. Omit or send null for Not Specified. See Distribution rules below. */
    public EventsGiveawaysCreateRequest selectionDistributionMethodId(Long value) { put("selection_distribution_method_id", value); return this; }

    public EventsGiveawaysCreateRequest selectionDistributionMethodId(long value) { put("selection_distribution_method_id", value); return this; }

    /** How many people will win or receive the giveaway. */
    public EventsGiveawaysCreateRequest numberOfWinnersRecipients(String value) { put("number_of_winners_recipients", value); return this; }

    /** Whether a winner must be present when selected. */
    public EventsGiveawaysCreateRequest mustBePresentToWin(Boolean value) { put("must_be_present_to_win", value); return this; }

    /** The Giveaway's payment status. Omit for N/A. Choosing a status other than Partially Paid clears the next partial payment due date. */
    public EventsGiveawaysCreateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsGiveawaysCreateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The Giveaway payment due date. */
    public EventsGiveawaysCreateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsGiveawaysCreateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsGiveawaysCreateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the giveaway payment. */
    public EventsGiveawaysCreateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** General notes about this Giveaway. */
    public EventsGiveawaysCreateRequest notes(String value) { put("notes", value); return this; }

    /** What is included in each item or package. */
    public EventsGiveawaysCreateRequest itemPackageDetails(String value) { put("item_package_details", value); return this; }

    /** How the items should be branded or customized. */
    public EventsGiveawaysCreateRequest brandingCustomization(String value) { put("branding_customization", value); return this; }

    /** What needs to be prepared before the giveaway. */
    public EventsGiveawaysCreateRequest preparationRequirements(String value) { put("preparation_requirements", value); return this; }

    /** How the items should be handled or stored. */
    public EventsGiveawaysCreateRequest handlingStorageRequirements(String value) { put("handling_storage_requirements", value); return this; }

    /** Who the giveaway is intended for and how they will use it. */
    public EventsGiveawaysCreateRequest intendedUseRecipients(String value) { put("intended_use_recipients", value); return this; }

    /** Who is eligible to enter or receive the giveaway. */
    public EventsGiveawaysCreateRequest eligibilityRestrictions(String value) { put("eligibility_restrictions", value); return this; }

    /** How the items should be delivered or handed out. */
    public EventsGiveawaysCreateRequest fulfillmentInstructions(String value) { put("fulfillment_instructions", value); return this; }

    /** Results to record and follow-up work after the giveaway. */
    public EventsGiveawaysCreateRequest resultsFollowUp(String value) { put("results_follow_up", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsGiveawaysCreateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsGiveawaysCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysCreateRequest clear(String name) { put(name, null); return this; }
}
