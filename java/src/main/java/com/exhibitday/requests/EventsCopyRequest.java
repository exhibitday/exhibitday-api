// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for events.copy. */
public final class EventsCopyRequest extends RequestValues {
    /** Required. The ID of the existing Event to copy in your workspace. Get a current ID from GET /v1/events. */
    public EventsCopyRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsCopyRequest eventId(long value) { put("event_id", value); return this; }

    /** The new Event's name. Omit it to use Copy of followed by the source Event's name, shortened to fit if necessary. An explicitly blank or null name is refused unless $ignore_params_with_empty_values is enabled. */
    public EventsCopyRequest name(String value) { put("name", value); return this; }

    /** The new start date in yyyy-MM-dd format. Supply both dates or omit both to keep the source Event's dates. */
    public EventsCopyRequest startDate(String value) { put("start_date", value); return this; }

    /** The new end date in yyyy-MM-dd format, on or after start_date. Supply both dates or omit both. */
    public EventsCopyRequest endDate(String value) { put("end_date", value); return this; }

    /** An available Event participation status ID. Omit it to keep the source status if it is still available, or use Considering when it is no longer available. */
    public EventsCopyRequest participationTypeId(Long value) { put("participation_type_id", value); return this; }

    public EventsCopyRequest participationTypeId(long value) { put("participation_type_id", value); return this; }

    /** Copy the Information fields and their saved documents and custom fields. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyInfo(Boolean value) { put("copy_info", value); return this; }

    /** Copy Tasks, their named sections and saved attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyTasks(Boolean value) { put("copy_tasks", value); return this; }

    /** Copy Booth details, Booth Services and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyBooth(Boolean value) { put("copy_booth", value); return this; }

    /** Copy Attendee / Registration records and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyStaff(Boolean value) { put("copy_staff", value); return this; }

    /** Copy Travel Reservations and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyTravel(Boolean value) { put("copy_travel", value); return this; }

    /** Copy Shipments, their Shipment Components and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyShipments(Boolean value) { put("copy_shipments", value); return this; }

    /** Copy Giveaways and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyGiveaways(Boolean value) { put("copy_giveaways", value); return this; }

    /** Copy Sponsorships and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copySponsorships(Boolean value) { put("copy_sponsorships", value); return this; }

    /** Copy Playbook Activities and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyPlaybook(Boolean value) { put("copy_playbook", value); return this; }

    /** Copy Misc. Expenses &amp; Credits and their saved file attachments. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyMiscExpensesCredits(Boolean value) { put("copy_misc_expenses_credits", value); return this; }

    /** Copy the Event's budget amounts and budget notes. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyBudget(Boolean value) { put("copy_budget", value); return this; }

    /** Copy the Special tab's custom fields. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copySpecialTab(Boolean value) { put("copy_special_tab", value); return this; }

    /** Copy the Event Objectives and their priorities. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyObjectives(Boolean value) { put("copy_objectives", value); return this; }

    /** Also copy Booth Reservation and Booth Service costs, payment information and invoice attachments when copy_booth is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyBoothCosts(Boolean value) { put("copy_booth_costs", value); return this; }

    /** Also copy Attendee / Registration costs, payment information and invoice attachments when copy_staff is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyStaffCosts(Boolean value) { put("copy_staff_costs", value); return this; }

    /** Also copy Travel costs, payment information and invoice attachments when copy_travel is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyTravelCosts(Boolean value) { put("copy_travel_costs", value); return this; }

    /** Also copy Shipment costs, payment information and invoice attachments when copy_shipments is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyShipmentsCosts(Boolean value) { put("copy_shipments_costs", value); return this; }

    /** Also copy Giveaway costs, payment information and invoice attachments when copy_giveaways is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyGiveawaysCosts(Boolean value) { put("copy_giveaways_costs", value); return this; }

    /** Also copy Sponsorship costs, payment information and invoice attachments when copy_sponsorships is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copySponsorshipsCosts(Boolean value) { put("copy_sponsorships_costs", value); return this; }

    /** Also copy Misc. Expense / Credit amounts, payment information and invoice attachments when copy_misc_expenses_credits is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyMiscExpensesCreditsCosts(Boolean value) { put("copy_misc_expenses_credits_costs", value); return this; }

    /** Also copy Playbook Activity Costs and their invoice attachments when copy_playbook is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyPlaybookCosts(Boolean value) { put("copy_playbook_costs", value); return this; }

    /** Keep saved Information dates when copy_info is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyInfoDates(Boolean value) { put("copy_info_dates", value); return this; }

    /** Keep the source Tasks' stored assignee and tagged-people associations when copy_tasks is true. The default creates unassigned Tasks without tagged people. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest keepTaskAssignees(Boolean value) { put("keep_task_assignees", value); return this; }

    /** Keep Objective achievement scores and return-on-objectives notes when copy_objectives is true. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest copyObjectiveScores(Boolean value) { put("copy_objective_scores", value); return this; }

    /** Allow the usual copied-Event notifications for eligible copied people. Send false to suppress that copied batch; due-date reminders remain a separate behavior. Omitted, blank or null uses the documented default. */
    public EventsCopyRequest notify(Boolean value) { put("notify", value); return this; }

    /** How copied Tasks get due dates when copy_tasks is true. none leaves them empty; same_date keeps the stored dates; same_offset keeps each Task's calendar-day offset from the Event start date, applied to the new start date. Default: none. */
    public EventsCopyRequest taskDueDateMode(String value) { put("task_due_date_mode", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsCopyRequest clear(String name) { put(name, null); return this; }
}
