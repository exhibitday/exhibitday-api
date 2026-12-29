// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for assets.logs.list. */
public final class AssetsLogsListRequest extends RequestValues {
    /** Only return entries written by this user. */
    public AssetsLogsListRequest filterByActorUserId(String value) { put("filter_by_actor_user_id", value); return this; }

    /** Only return entries containing this text. */
    public AssetsLogsListRequest filterByLogEntryContainsText(String value) { put("filter_by_log_entry_contains_text", value); return this; }

    /** Only return entries at or after this timestamp. */
    public AssetsLogsListRequest filterByCreateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_create_timestamp_greater_than_or_equal_to", value); return this; }

    /** Only return entries at or before this timestamp. */
    public AssetsLogsListRequest filterByCreateTimestampSmallerThanOrEqualTo(String value) { put("filter_by_create_timestamp_smaller_than_or_equal_to", value); return this; }

    /** Only return entries filed under this Event ID in your workspace’s history. */
    public AssetsLogsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public AssetsLogsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Only return entries filed under this Event tab ID. GET /v1/references/event_tabs lists your workspace's tabs. */
    public AssetsLogsListRequest filterByEventTabId(Long value) { put("filter_by_event_tab_id", value); return this; }

    public AssetsLogsListRequest filterByEventTabId(long value) { put("filter_by_event_tab_id", value); return this; }

    /** Only return entries associated with the selected context. Omit to include all contexts. Workspace means an entry with none of the other associations; an entry can belong to more than one other context. Unsupported values are refused. Values are case-insensitive. */
    public AssetsLogsListRequest filterByContextType(String value) { put("filter_by_context_type", value); return this; }

    /** Sort entries newest first (the default) or oldest first. The full saved timestamp is used, with the entry ID breaking ties in the same direction. Responses display whole seconds. Unsupported values are refused. Use the values exactly as shown (lowercase). */
    public AssetsLogsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** The maximum number of matching entries to return. */
    public AssetsLogsListRequest limit(Long value) { put("$limit", value); return this; }

    public AssetsLogsListRequest limit(long value) { put("$limit", value); return this; }

    /** The number of matching entries to skip. */
    public AssetsLogsListRequest offset(Long value) { put("$offset", value); return this; }

    public AssetsLogsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsLogsListRequest clear(String name) { put(name, null); return this; }
}
