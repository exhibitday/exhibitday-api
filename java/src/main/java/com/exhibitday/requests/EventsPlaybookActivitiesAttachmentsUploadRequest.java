// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.playbookActivities.attachments.upload. */
public final class EventsPlaybookActivitiesAttachmentsUploadRequest extends RequestValues {
    /** Required. The ID of the Playbook activity, from Retrieve Playbook Activities (GET /v1/events/playbook_activities) or its add response. */
    public EventsPlaybookActivitiesAttachmentsUploadRequest playbookActivityId(Long value) { put("playbook_activity_id", value); return this; }

    public EventsPlaybookActivitiesAttachmentsUploadRequest playbookActivityId(long value) { put("playbook_activity_id", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsPlaybookActivitiesAttachmentsUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Required. The File Attachments to upload. */
    public EventsPlaybookActivitiesAttachmentsUploadRequest file(List<FileUpload> value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesAttachmentsUploadRequest clear(String name) { put(name, null); return this; }
}
