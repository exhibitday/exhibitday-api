// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.comments.update. */
public final class TasksCommentsUpdateRequest extends RequestValues {
    /** Required. The Id of the task comment you would like to update. */
    public TasksCommentsUpdateRequest id(Long value) { put("id", value); return this; }

    public TasksCommentsUpdateRequest id(long value) { put("id", value); return this; }

    /** Required. The text that will replace the existing comment, including any formatting previously applied in ExhibitDay. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. */
    public TasksCommentsUpdateRequest comment(String value) { put("comment", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public TasksCommentsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksCommentsUpdateRequest clear(String name) { put(name, null); return this; }
}
