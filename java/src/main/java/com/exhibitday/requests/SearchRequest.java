// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for search. */
public final class SearchRequest extends RequestValues {
    /** The kinds of records to search. */
    public SearchRequest recordTypes(String value) { put("record_types", value); return this; }

    /** Set to false to leave out past Events. */
    public SearchRequest includePastEvents(Boolean value) { put("include_past_events", value); return this; }

    /** Set to false to leave out Completed Tasks. */
    public SearchRequest includeCompletedTasks(Boolean value) { put("include_completed_tasks", value); return this; }

    /** Set to false to leave out Archived Assets. */
    public SearchRequest includeArchivedAssets(Boolean value) { put("include_archived_assets", value); return this; }

    /** The most matches to return. */
    public SearchRequest limit(Long value) { put("$limit", value); return this; }

    public SearchRequest limit(long value) { put("$limit", value); return this; }

    /** How many matches to skip. */
    public SearchRequest offset(Long value) { put("$offset", value); return this; }

    public SearchRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public SearchRequest clear(String name) { put(name, null); return this; }
}
