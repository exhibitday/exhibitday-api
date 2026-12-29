// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for financials.eventCosts.list. */
public final class FinancialsEventCostsListRequest extends RequestValues {
    /** Return costs for this Event only. Omit to return costs for all Events that match the other filters. */
    public FinancialsEventCostsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public FinancialsEventCostsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Include Events that start on or after this date. */
    public FinancialsEventCostsListRequest filterByEventStartDateGreaterThanOrEqualTo(String value) { put("filter_by_event_start_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that start on or after this date. */
    public FinancialsEventCostsListRequest filterByEventStartDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_event_start_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that start on or before this date. */
    public FinancialsEventCostsListRequest filterByEventStartDateSmallerThanOrEqualTo(String value) { put("filter_by_event_start_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that start on or before this date. */
    public FinancialsEventCostsListRequest filterByEventStartDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_event_start_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that end on or after this date. */
    public FinancialsEventCostsListRequest filterByEventEndDateGreaterThanOrEqualTo(String value) { put("filter_by_event_end_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that end on or after this date. */
    public FinancialsEventCostsListRequest filterByEventEndDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_event_end_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that end on or before this date. */
    public FinancialsEventCostsListRequest filterByEventEndDateSmallerThanOrEqualTo(String value) { put("filter_by_event_end_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that end on or before this date. */
    public FinancialsEventCostsListRequest filterByEventEndDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_event_end_date_smaller_than_or_equal_to", value); return this; }

    /** Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored. */
    public FinancialsEventCostsListRequest filterByEventStartDateCategory(String value) { put("filter_by_event_start_date_category", value); return this; }

    /** Include Events that start in this fiscal year, using the same fiscal-year start month as Annual Budgets. Events must also match any start or end date filters you supply. Use either this filter or `filter_by_event_start_date_category`. If the date bounds don't overlap, the response contains an empty list and a warning. */
    public FinancialsEventCostsListRequest filterByBudgetYear(BigDecimal value) { put("filter_by_budget_year", value); return this; }

    /** The maximum number of cost records to return. Omit to return all remaining matches. Use `$offset` for paging. `total_records` and the `X-Total-Count` header give the full count. `has_more` tells you whether more records are available. */
    public FinancialsEventCostsListRequest limit(Long value) { put("$limit", value); return this; }

    public FinancialsEventCostsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many cost records to skip. For the next page, add the number of records you received to the current offset. */
    public FinancialsEventCostsListRequest offset(Long value) { put("$offset", value); return this; }

    public FinancialsEventCostsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public FinancialsEventCostsListRequest clear(String name) { put(name, null); return this; }
}
