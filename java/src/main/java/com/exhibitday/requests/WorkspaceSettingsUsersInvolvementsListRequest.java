// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.users.involvements.list. */
public final class WorkspaceSettingsUsersInvolvementsListRequest extends RequestValues {
    /** Only return Events where the member has this involvement. Leave it out to match any involvement. Use the exact lower-case value. */
    public WorkspaceSettingsUsersInvolvementsListRequest filterByInvolvement(String value) { put("filter_by_involvement", value); return this; }

    /** Only include Events that have ended, or Events that are upcoming or in progress. Leave it out for both. This uses the full Event date range and your workspace time zone. Surrounding spaces and letter case are ignored. Sending JSON null is the same as leaving this filter out. */
    public WorkspaceSettingsUsersInvolvementsListRequest filterByEventDateCategory(String value) { put("filter_by_event_date_category", value); return this; }

    /** The most matching records to return (a whole number of 1 or more). Leave it out to return all remaining matching records. */
    public WorkspaceSettingsUsersInvolvementsListRequest limit(Long value) { put("$limit", value); return this; }

    public WorkspaceSettingsUsersInvolvementsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching records to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
    public WorkspaceSettingsUsersInvolvementsListRequest offset(Long value) { put("$offset", value); return this; }

    public WorkspaceSettingsUsersInvolvementsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sort by Event start date. If you omit this option, past Events sort newest first and other results sort oldest first. Event ID breaks ties in the same direction. */
    public WorkspaceSettingsUsersInvolvementsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUsersInvolvementsListRequest clear(String name) { put(name, null); return this; }
}
