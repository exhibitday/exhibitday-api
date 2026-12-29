// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.customFieldFiles.upload. */
public final class EventsCustomFieldFilesUploadRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsCustomFieldFilesUploadRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsCustomFieldFilesUploadRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The exact custom_ID name of the Event's custom File field, such as custom_12345. Its current definition selects the tab; do not send a tab flag. Use the query string, form or a header. Matching copies of a selector count once. Cookies and JSON-body selectors do not select these file fields. */
    public EventsCustomFieldFilesUploadRequest fieldName(String value) { put("field_name", value); return this; }

    /** Required. One complete multipart/form-data file part named file. The supported extensions, 25 MiB file limit and complete-request limit apply. A website link is not accepted. */
    public EventsCustomFieldFilesUploadRequest file(FileUpload value) { put("file", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsCustomFieldFilesUploadRequest clear(String name) { put(name, null); return this; }
}
