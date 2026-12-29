// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.giveaways.update. */
public final class EventsGiveawaysUpdateRequest extends RequestValues {
    /** Required. The ID of the Giveaway. */
    public EventsGiveawaysUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsGiveawaysUpdateRequest id(long value) { put("id", value); return this; }

    /** A name for the Giveaway, such as Welcome kits. */
    public EventsGiveawaysUpdateRequest name(String value) { put("name", value); return this; }

    /** Where the giveaway items will come from. Omit or leave blank to keep it; null cannot clear it. Older unspecified Sources can remain unchanged. See Choosing a source below for supplier fields and linked inventory. */
    public EventsGiveawaysUpdateRequest itemSourceId(Long value) { put("item_source_id", value); return this; }

    public EventsGiveawaysUpdateRequest itemSourceId(long value) { put("item_source_id", value); return this; }

    /** Whether the supplier items have been acquired. This applies only when Source includes a supplier. Omit or leave blank to keep it unless its source group changes. Null resets supplier items to Need to Acquire. Existing Inventory clears this status. */
    public EventsGiveawaysUpdateRequest acquisitionStatusId(Long value) { put("acquisition_status_id", value); return this; }

    public EventsGiveawaysUpdateRequest acquisitionStatusId(long value) { put("acquisition_status_id", value); return this; }

    /** The deadline to purchase or secure the supplier items. */
    public EventsGiveawaysUpdateRequest acquireByDate(String value) { put("acquire_by_date", value); return this; }

    /** The supplier or source of purchased items. */
    public EventsGiveawaysUpdateRequest supplierSource(String value) { put("supplier_source", value); return this; }

    /** The supplier contact's name. */
    public EventsGiveawaysUpdateRequest contactName(String value) { put("contact_name", value); return this; }

    /** The supplier contact's email address. */
    public EventsGiveawaysUpdateRequest contactEmail(String value) { put("contact_email", value); return this; }

    /** The supplier contact's phone number. */
    public EventsGiveawaysUpdateRequest contactPhone(String value) { put("contact_phone", value); return this; }

    /** A link to order the items or manage the purchase. */
    public EventsGiveawaysUpdateRequest productOrderUrl(String value) { put("product_order_url", value); return this; }

    /** The date the supplier purchase or arrangement was confirmed. */
    public EventsGiveawaysUpdateRequest acquiredDate(String value) { put("acquired_date", value); return this; }

    /** The supplier's order or reference number. */
    public EventsGiveawaysUpdateRequest orderReferenceNumber(String value) { put("order_reference_number", value); return this; }

    /** How many items or packages you plan to use. */
    public EventsGiveawaysUpdateRequest plannedQuantity(String value) { put("planned_quantity", value); return this; }

    /** What someone needs to do to enter or qualify. Null means Not Specified. Omit or leave blank to keep it. */
    public EventsGiveawaysUpdateRequest entryMethodId(Long value) { put("entry_method_id", value); return this; }

    public EventsGiveawaysUpdateRequest entryMethodId(long value) { put("entry_method_id", value); return this; }

    /** A link to the giveaway's entry rules. */
    public EventsGiveawaysUpdateRequest entryRulesUrl(String value) { put("entry_rules_url", value); return this; }

    /** How winners are chosen or the items are distributed. Null means Not Specified. Omit or leave blank to keep it. See Distribution rules below. */
    public EventsGiveawaysUpdateRequest selectionDistributionMethodId(Long value) { put("selection_distribution_method_id", value); return this; }

    public EventsGiveawaysUpdateRequest selectionDistributionMethodId(long value) { put("selection_distribution_method_id", value); return this; }

    /** How many people will win or receive the giveaway. */
    public EventsGiveawaysUpdateRequest numberOfWinnersRecipients(String value) { put("number_of_winners_recipients", value); return this; }

    /** Whether a winner must be present when selected. */
    public EventsGiveawaysUpdateRequest mustBePresentToWin(Boolean value) { put("must_be_present_to_win", value); return this; }

    /** The Giveaway's payment status. Omit or leave blank to keep it; null resets it to N/A. Choosing a status other than Partially Paid clears the next partial payment due date. */
    public EventsGiveawaysUpdateRequest paymentStatusId(Long value) { put("payment_status_id", value); return this; }

    public EventsGiveawaysUpdateRequest paymentStatusId(long value) { put("payment_status_id", value); return this; }

    /** The Giveaway payment due date. */
    public EventsGiveawaysUpdateRequest paymentDueDate(String value) { put("payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsGiveawaysUpdateRequest nextPaymentDueDate(String value) { put("next_payment_due_date", value); return this; }

    /** The next partial payment due date. */
    public EventsGiveawaysUpdateRequest nextPaymentDueDate(LocalDate value) { put("next_payment_due_date", value); return this; }

    /** Notes about the giveaway payment. */
    public EventsGiveawaysUpdateRequest paymentNotes(String value) { put("payment_notes", value); return this; }

    /** General notes about this Giveaway. */
    public EventsGiveawaysUpdateRequest notes(String value) { put("notes", value); return this; }

    /** What is included in each item or package. */
    public EventsGiveawaysUpdateRequest itemPackageDetails(String value) { put("item_package_details", value); return this; }

    /** How the items should be branded or customized. */
    public EventsGiveawaysUpdateRequest brandingCustomization(String value) { put("branding_customization", value); return this; }

    /** What needs to be prepared before the giveaway. */
    public EventsGiveawaysUpdateRequest preparationRequirements(String value) { put("preparation_requirements", value); return this; }

    /** How the items should be handled or stored. */
    public EventsGiveawaysUpdateRequest handlingStorageRequirements(String value) { put("handling_storage_requirements", value); return this; }

    /** Who the giveaway is intended for and how they will use it. */
    public EventsGiveawaysUpdateRequest intendedUseRecipients(String value) { put("intended_use_recipients", value); return this; }

    /** Who is eligible to enter or receive the giveaway. */
    public EventsGiveawaysUpdateRequest eligibilityRestrictions(String value) { put("eligibility_restrictions", value); return this; }

    /** How the items should be delivered or handed out. */
    public EventsGiveawaysUpdateRequest fulfillmentInstructions(String value) { put("fulfillment_instructions", value); return this; }

    /** Results to record and follow-up work after the giveaway. */
    public EventsGiveawaysUpdateRequest resultsFollowUp(String value) { put("results_follow_up", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsGiveawaysUpdateRequest cost(CostInput value) { put("cost", value); return this; }

    /** The full cost, as a number or an object with amount and/or cost_center_breakdown. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public EventsGiveawaysUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The record_revision from an earlier read of this Giveaway. */
    public EventsGiveawaysUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysUpdateRequest clear(String name) { put(name, null); return this; }
}
