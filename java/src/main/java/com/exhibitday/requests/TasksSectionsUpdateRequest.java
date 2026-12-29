// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.sections.update. */
public final class TasksSectionsUpdateRequest extends RequestValues {
    /** Required. The ID of the Task Section you want to update. */
    public TasksSectionsUpdateRequest id(Long value) { put("id", value); return this; }

    public TasksSectionsUpdateRequest id(long value) { put("id", value); return this; }

    /** The new name, such as High Priority or In Progress. Omit it to keep the current name. */
    public TasksSectionsUpdateRequest name(String value) { put("name", value); return this; }

    /** The `record_revision` returned when you last retrieved this Task Section. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public TasksSectionsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksSectionsUpdateRequest clear(String name) { put(name, null); return this; }
}
