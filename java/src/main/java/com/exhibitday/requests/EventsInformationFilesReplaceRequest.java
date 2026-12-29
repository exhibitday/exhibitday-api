// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.FileUpload;
import com.exhibitday.RequestValues;

/** Values for events.informationFiles.replace. */
public final class EventsInformationFilesReplaceRequest extends RequestValues {
    /** Required. The id of the Event whose Information document you would like to retrieve or change. The Event must belong to your workspace. */
    public EventsInformationFilesReplaceRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsInformationFilesReplaceRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The Information document to retrieve or change. Use the field name exactly as shown; it is case-sensitive. */
    public EventsInformationFilesReplaceRequest fieldName(String value) { put("field_name", value); return this; }

    /** Send one complete file, or use url with no file part. The same supported file types and size limit as the Web app apply, including documents, images, email files and ZIP files; these fields are not limited to PDF and images. The full extension list and size limit are shown below. */
    public EventsInformationFilesReplaceRequest file(FileUpload value) { put("file", value); return this; }

    /** An HTTP(S) link in multipart form data, with no file part. http:// is added if omitted. The link must fit within 2,000 characters. Use DELETE to clear the field; null or empty url is invalid here. The server does not open the link. */
    public EventsInformationFilesReplaceRequest url(String value) { put("url", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsInformationFilesReplaceRequest clear(String name) { put(name, null); return this; }
}
