// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for workspaceSettings.logs.list. */
public final class WorkspaceSettingsLogsListRequest extends RequestValues {
    /** The most entries to return (a whole number of 1 or more). Leave it out to return all remaining matching entries. */
    public WorkspaceSettingsLogsListRequest limit(Long value) { put("$limit", value); return this; }

    public WorkspaceSettingsLogsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching entries to skip (a whole number of 0 or more; 0 by default). Use this with $limit to read the next page. */
    public WorkspaceSettingsLogsListRequest offset(Long value) { put("$offset", value); return this; }

    public WorkspaceSettingsLogsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public WorkspaceSettingsLogsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Only include entries written by the user with this id. Treat the id as text. Older entries can match a former user without exposing their account information. */
    public WorkspaceSettingsLogsListRequest filterByActorUserId(String value) { put("filter_by_actor_user_id", value); return this; }

    /** Only include entries containing this text, up to 3,000 characters. Letter case, accents and spaces before or after your text are ignored. Search characters such as % and _ are matched as text, not as wildcards. */
    public WorkspaceSettingsLogsListRequest filterByLogEntryContainsText(String value) { put("filter_by_log_entry_contains_text", value); return this; }

    /** Include entries created at or after this timestamp. Filters use the whole seconds shown in responses, so a fractional lower bound starts at the next whole second. */
    public WorkspaceSettingsLogsListRequest filterByCreateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_create_timestamp_greater_than_or_equal_to", value); return this; }

    /** Include entries created at or before this timestamp, including every entry in its displayed second. It can't be earlier than the lower bound. */
    public WorkspaceSettingsLogsListRequest filterByCreateTimestampSmallerThanOrEqualTo(String value) { put("filter_by_create_timestamp_smaller_than_or_equal_to", value); return this; }

    /** Only include entries filed under this Event id in your workspace history. */
    public WorkspaceSettingsLogsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public WorkspaceSettingsLogsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Only include entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
    public WorkspaceSettingsLogsListRequest filterByEventTabId(Long value) { put("filter_by_event_tab_id", value); return this; }

    public WorkspaceSettingsLogsListRequest filterByEventTabId(long value) { put("filter_by_event_tab_id", value); return this; }

    /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
    public WorkspaceSettingsLogsListRequest filterByContextType(String value) { put("filter_by_context_type", value); return this; }

    /** Only include entries filed under this Asset id. Supply a positive whole number. */
    public WorkspaceSettingsLogsListRequest filterByAssetId(Long value) { put("filter_by_asset_id", value); return this; }

    public WorkspaceSettingsLogsListRequest filterByAssetId(long value) { put("filter_by_asset_id", value); return this; }

    /** Only include entries filed under this Storage Location id. Supply a positive whole number. */
    public WorkspaceSettingsLogsListRequest filterByStorageLocationId(Long value) { put("filter_by_storage_location_id", value); return this; }

    public WorkspaceSettingsLogsListRequest filterByStorageLocationId(long value) { put("filter_by_storage_location_id", value); return this; }

    /** Only include entries filed under this Task id. Supply a positive whole number. */
    public WorkspaceSettingsLogsListRequest filterByTaskId(Long value) { put("filter_by_task_id", value); return this; }

    public WorkspaceSettingsLogsListRequest filterByTaskId(long value) { put("filter_by_task_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsLogsListRequest clear(String name) { put(name, null); return this; }
}
