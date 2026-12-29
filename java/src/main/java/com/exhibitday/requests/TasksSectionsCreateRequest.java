// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.sections.create. */
public final class TasksSectionsCreateRequest extends RequestValues {
    /** Required. The existing Event in your workspace whose task sections you want to use. */
    public TasksSectionsCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public TasksSectionsCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The section name, up to 100 UTF-16 characters. It can't be blank. Uncategorized and its reserved variants represent tasks without a saved section. Duplicate section names are allowed. */
    public TasksSectionsCreateRequest name(String value) { put("name", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksSectionsCreateRequest clear(String name) { put(name, null); return this; }
}
