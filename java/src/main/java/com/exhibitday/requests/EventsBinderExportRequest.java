// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.binder.export. */
public final class EventsBinderExportRequest extends RequestValues {
    /** The document format. Leave it out to get a PDF. Word requires a plan that includes Event Binders. Values are not case-sensitive. A blank value is refused unless $ignore_params_with_empty_values is true. */
    public EventsBinderExportRequest format(String value) { put("format", value); return this; }

    /** Include the cover page. */
    public EventsBinderExportRequest includeCoverPage(Boolean value) { put("include_cover_page", value); return this; }

    /** Include Event Information. */
    public EventsBinderExportRequest includeInfo(Boolean value) { put("include_info", value); return this; }

    /** Include the workspace's Special tab. */
    public EventsBinderExportRequest includeSpecialTab(Boolean value) { put("include_special_tab", value); return this; }

    /** Include the Booth section. */
    public EventsBinderExportRequest includeBooth(Boolean value) { put("include_booth", value); return this; }

    /** Include permitted Booth cost and payment details. */
    public EventsBinderExportRequest includeBoothCosts(Boolean value) { put("include_booth_costs", value); return this; }

    /** Include Booth Services. */
    public EventsBinderExportRequest includeBoothServices(Boolean value) { put("include_booth_services", value); return this; }

    /** Include permitted Booth Service cost and payment details. */
    public EventsBinderExportRequest includeBoothServicesCosts(Boolean value) { put("include_booth_services_costs", value); return this; }

    /** Include Staff. */
    public EventsBinderExportRequest includeStaff(Boolean value) { put("include_staff", value); return this; }

    /** Include permitted Staff cost and payment details. */
    public EventsBinderExportRequest includeStaffCosts(Boolean value) { put("include_staff_costs", value); return this; }

    /** Include Travel Reservations. */
    public EventsBinderExportRequest includeTravel(Boolean value) { put("include_travel", value); return this; }

    /** Include permitted Travel cost and payment details. */
    public EventsBinderExportRequest includeTravelCosts(Boolean value) { put("include_travel_costs", value); return this; }

    /** Include Asset Reservations and their Optional Accessories. */
    public EventsBinderExportRequest includeAssetReservations(Boolean value) { put("include_asset_reservations", value); return this; }

    /** Include Giveaways. */
    public EventsBinderExportRequest includeGiveaways(Boolean value) { put("include_giveaways", value); return this; }

    /** Include permitted Giveaway cost and payment details. */
    public EventsBinderExportRequest includeGiveawaysCosts(Boolean value) { put("include_giveaways_costs", value); return this; }

    /** Include Shipments. */
    public EventsBinderExportRequest includeShipments(Boolean value) { put("include_shipments", value); return this; }

    /** Include permitted Shipment cost and payment details. */
    public EventsBinderExportRequest includeShipmentsCosts(Boolean value) { put("include_shipments_costs", value); return this; }

    /** Include Sponsorships. */
    public EventsBinderExportRequest includeSponsorships(Boolean value) { put("include_sponsorships", value); return this; }

    /** Include permitted Sponsorship cost and payment details. */
    public EventsBinderExportRequest includeSponsorshipsCosts(Boolean value) { put("include_sponsorships_costs", value); return this; }

    /** Include Tasks in the Event's section order. */
    public EventsBinderExportRequest includeTasks(Boolean value) { put("include_tasks", value); return this; }

    /** Include Playbook Activities. */
    public EventsBinderExportRequest includePlaybook(Boolean value) { put("include_playbook", value); return this; }

    /** Include permitted Playbook cost and payment details. */
    public EventsBinderExportRequest includePlaybookCosts(Boolean value) { put("include_playbook_costs", value); return this; }

    /** Include Miscellaneous Expenses and Credits. */
    public EventsBinderExportRequest includeMiscExpensesCredits(Boolean value) { put("include_misc_expenses_credits", value); return this; }

    /** Include permitted Miscellaneous Expense and Credit amounts and payment details. */
    public EventsBinderExportRequest includeMiscExpensesCreditsCosts(Boolean value) { put("include_misc_expenses_credits_costs", value); return this; }

    /** Include the Event Budget summary when available. */
    public EventsBinderExportRequest includeBudget(Boolean value) { put("include_budget", value); return this; }

    /** Include the Event's ROI summary when available. */
    public EventsBinderExportRequest includeRoi(Boolean value) { put("include_roi", value); return this; }

    /** Include the Event's Objectives and ROO summary when available. */
    public EventsBinderExportRequest includeRoo(Boolean value) { put("include_roo", value); return this; }
}
