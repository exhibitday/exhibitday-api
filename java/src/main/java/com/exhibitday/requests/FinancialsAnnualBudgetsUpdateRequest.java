// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for financials.annualBudgets.update. */
public final class FinancialsAnnualBudgetsUpdateRequest extends RequestValues {
    /** Required. The budget year to update. To set up an eligible year, supply at least one budget field and omit `expected_revision`. A saved budget cannot be moved to a different year. */
    public FinancialsAnnualBudgetsUpdateRequest budgetYear(BigDecimal value) { put("budget_year", value); return this; }

    /** The planned number of Events, as a whole number from 0 through 2,147,483,647. Omit or leave blank to keep the current number. This field cannot be cleared. */
    public FinancialsAnnualBudgetsUpdateRequest plannedNumEvents(BigDecimal value) { put("planned_num_events", value); return this; }

    /** The planned Exhibit amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount */
    public FinancialsAnnualBudgetsUpdateRequest plannedExhibitAmount(BigDecimal value) { put("planned_exhibit_amount", value); return this; }

    /** The planned Sponsorship amount in your workspace currency, from 0 through 999,999,999,999,999.99. Send a number without currency symbols or grouping commas. Values are rounded to two decimal places with midpoint values away from zero, matching the budget editor. Omit or leave blank to keep the current amount */
    public FinancialsAnnualBudgetsUpdateRequest plannedSponsorshipAmount(BigDecimal value) { put("planned_sponsorship_amount", value); return this; }

    /** Send Budget Notes as plain text with line breaks. Omit or leave blank to keep the current Notes. Send `null` to clear them. When saved Notes already exceed a limit, an update can keep or shorten them. */
    public FinancialsAnnualBudgetsUpdateRequest notes(String value) { put("notes", value); return this; }

    /** The revision from the same Annual Budget year. Omit it to initialize an available missing year or save without a revision check. */
    public FinancialsAnnualBudgetsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }
}
