// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.miscExpensesCredits.invoice.replace. */
public final class EventsMiscExpensesCreditsInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Misc. Expense / Credit, from Retrieve Misc. Expenses &amp; Credits (GET /v1/events/misc_expenses_credits) or its add response. */
    public EventsMiscExpensesCreditsInvoiceReplaceRequest miscExpenseCreditId(Long value) { put("misc_expense_credit_id", value); return this; }

    public EventsMiscExpensesCreditsInvoiceReplaceRequest miscExpenseCreditId(long value) { put("misc_expense_credit_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsMiscExpensesCreditsInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsMiscExpensesCreditsInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
