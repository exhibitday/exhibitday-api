// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.giveaways.attachments.upload. */
public final class EventsGiveawaysAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Giveaway, from Retrieve Giveaways (GET /v1/events/giveaways) or its add response. */
    public EventsGiveawaysAttachmentsUploadRequest giveawayId(Long value) { put("giveaway_id", value); return this; }

    public EventsGiveawaysAttachmentsUploadRequest giveawayId(long value) { put("giveaway_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsGiveawaysAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsGiveawaysAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsGiveawaysAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
