// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.resources;

import com.exhibitday.Transport;

/** Calls for financials. */
public final class FinancialsResource {
    private final Transport transport;
    private final FinancialsAnnualBudgetsResource annualBudgets;
    private final FinancialsCostCenterBreakdownResource costCenterBreakdown;
    private final FinancialsBudgetsResource budgets;
    private final FinancialsEventCostsResource eventCosts;
    private final FinancialsMiscAnnualExpensesResource miscAnnualExpenses;
    private final FinancialsMiscAnnualExpenseCostsResource miscAnnualExpenseCosts;

    FinancialsResource(Transport transport) {
        this.transport = transport;
        this.annualBudgets = new FinancialsAnnualBudgetsResource(transport);
        this.costCenterBreakdown = new FinancialsCostCenterBreakdownResource(transport);
        this.budgets = new FinancialsBudgetsResource(transport);
        this.eventCosts = new FinancialsEventCostsResource(transport);
        this.miscAnnualExpenses = new FinancialsMiscAnnualExpensesResource(transport);
        this.miscAnnualExpenseCosts = new FinancialsMiscAnnualExpenseCostsResource(transport);
    }

    public FinancialsAnnualBudgetsResource annualBudgets() { return annualBudgets; }

    public FinancialsCostCenterBreakdownResource costCenterBreakdown() { return costCenterBreakdown; }

    public FinancialsBudgetsResource budgets() { return budgets; }

    public FinancialsEventCostsResource eventCosts() { return eventCosts; }

    public FinancialsMiscAnnualExpensesResource miscAnnualExpenses() { return miscAnnualExpenses; }

    public FinancialsMiscAnnualExpenseCostsResource miscAnnualExpenseCosts() { return miscAnnualExpenseCosts; }
}
