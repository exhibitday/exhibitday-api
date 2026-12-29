// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.sections.delete. */
public final class TasksSectionsDeleteRequest extends RequestValues {
    /** Omit this option, leave it blank, or send true to keep this section's tasks and move them to Uncategorized after its current tasks. Send false only to permanently delete the section's tasks, comments, attachments and related-item links. This does not send assignment emails. JSON null is refused. */
    public TasksSectionsDeleteRequest keepTasks(Boolean value) { put("keep_tasks", value); return this; }
}
