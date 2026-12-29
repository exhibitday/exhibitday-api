// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.playbookActivityCosts.invoice.replace. */
public final class EventsPlaybookActivityCostsInvoiceReplaceRequest extends RequestValues {
    /** Required. The ID of the Playbook cost entry. */
    public EventsPlaybookActivityCostsInvoiceReplaceRequest playbookActivityCostId(Long value) { put("playbook_activity_cost_id", value); return this; }

    public EventsPlaybookActivityCostsInvoiceReplaceRequest playbookActivityCostId(long value) { put("playbook_activity_cost_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsPlaybookActivityCostsInvoiceReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivityCostsInvoiceReplaceRequest clear(String name) { put(name, null); return this; }
}
