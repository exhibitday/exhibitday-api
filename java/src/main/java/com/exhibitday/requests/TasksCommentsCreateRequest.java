// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.comments.create. */
public final class TasksCommentsCreateRequest extends RequestValues {
    /** Required. The id of the task you would like to add the comment to. */
    public TasksCommentsCreateRequest taskId(Long value) { put("task_id", value); return this; }

    public TasksCommentsCreateRequest taskId(long value) { put("task_id", value); return this; }

    /** Required. The text of the comment you would like to add. Only accepts plain text. Any HTML tags will be stripped. Newline characters are displayed as line breaks in ExhibitDay and remain newline characters in API responses. Accepts up to 15,000 characters (some symbols count as two characters). */
    public TasksCommentsCreateRequest comment(String value) { put("comment", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksCommentsCreateRequest clear(String name) { put(name, null); return this; }
}
