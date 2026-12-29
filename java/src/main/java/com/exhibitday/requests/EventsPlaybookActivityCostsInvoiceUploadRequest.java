// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.playbookActivityCosts.invoice.upload. */
public final class EventsPlaybookActivityCostsInvoiceUploadRequest extends RequestValues {
    /** Required. The ID of the Playbook cost entry. */
    public EventsPlaybookActivityCostsInvoiceUploadRequest playbookActivityCostId(Long value) { put("playbook_activity_cost_id", value); return this; }

    public EventsPlaybookActivityCostsInvoiceUploadRequest playbookActivityCostId(long value) { put("playbook_activity_cost_id", value); return this; }

    /** Required. The Invoice Attachment to upload. */
    public EventsPlaybookActivityCostsInvoiceUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivityCostsInvoiceUploadRequest clear(String name) { put(name, null); return this; }
}
