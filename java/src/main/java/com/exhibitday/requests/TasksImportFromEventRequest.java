// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for tasks.importFromEvent. */
public final class TasksImportFromEventRequest extends RequestValues {
    /** Required. The ID of the existing Event whose Tasks you want to copy. It must be a different Event in your workspace. */
    public TasksImportFromEventRequest sourceEventId(Long value) { put("source_event_id", value); return this; }

    public TasksImportFromEventRequest sourceEventId(long value) { put("source_event_id", value); return this; }

    /** Required. The ID of the Event that will receive the copied Tasks. */
    public TasksImportFromEventRequest eventId(Long value) { put("event_id", value); return this; }

    public TasksImportFromEventRequest eventId(long value) { put("event_id", value); return this; }

    /** An optional nonempty JSON array of distinct positive Task IDs from the source Event, or one Task ID on its own (a list of one). Omit this parameter to copy all its Tasks. An ID that is not (or no longer) a Task of the source Event is skipped: the other Tasks are copied and a warning names each skipped ID. */
    public TasksImportFromEventRequest taskIds(List<Long> value) { put("task_ids", value); return this; }

    /** An existing Task Section under the target Event. Omit it, or send JSON null or blank, to place the copied Tasks in Uncategorized. This does not copy the source section. */
    public TasksImportFromEventRequest taskSectionId(Long value) { put("task_section_id", value); return this; }

    public TasksImportFromEventRequest taskSectionId(long value) { put("task_section_id", value); return this; }

    /** Send true to keep current eligible assignees and tagged people. The default false creates unassigned Tasks without tagged people. It sends no new assignment or tagging emails. */
    public TasksImportFromEventRequest keepAssignees(Boolean value) { put("keep_assignees", value); return this; }

    /** Choose how copied Tasks get due dates. Omit this field to leave them empty. You can keep the original dates or keep each Task's calendar-day offset from the source Event start date, measured from the target Event start date. If a resulting date is outside the supported range, no Tasks are copied. */
    public TasksImportFromEventRequest dueDateMode(String value) { put("due_date_mode", value); return this; }

    /** Send true to copy each selected Task's saved attachments that your access allows. The default is false. The attachments are added to the new Tasks right away, and their files are copied in the background shortly after. Source files are never changed. */
    public TasksImportFromEventRequest keepAttachments(Boolean value) { put("keep_attachments", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksImportFromEventRequest clear(String name) { put(name, null); return this; }
}
