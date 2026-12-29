// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for tasks.comments.list. */
public final class TasksCommentsListRequest extends RequestValues {
    /** Only include task comments for tasks from this given event. */
    public TasksCommentsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public TasksCommentsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Only include task comments for this specific task. */
    public TasksCommentsListRequest filterByTaskId(Long value) { put("filter_by_task_id", value); return this; }

    public TasksCommentsListRequest filterByTaskId(long value) { put("filter_by_task_id", value); return this; }

    /** Set to `true` to include the Task object with each comment. This increases response size and can slow the request. */
    public TasksCommentsListRequest hydrateTask(Boolean value) { put("hydrate_task", value); return this; }

    /** Only include the comments made by this user. Use the user's id from /v1/references/users_and_resources. */
    public TasksCommentsListRequest filterByCommenterUserId(String value) { put("filter_by_commenter_user_id", value); return this; }

    /** Sorts comments by when they were created or last updated. Omit, or use an unrecognized value, to group comments by Task in the Retrieve Tasks order, oldest first within each Task. */
    public TasksCommentsListRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Only include task comments that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give comment_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
    public TasksCommentsListRequest filterByLastUpdateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_last_update_timestamp_greater_than_or_equal_to", value); return this; }

    /** The most task comments to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task comment and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
    public TasksCommentsListRequest limit(Long value) { put("$limit", value); return this; }

    public TasksCommentsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many task comments to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of task comments you received to $offset. */
    public TasksCommentsListRequest offset(Long value) { put("$offset", value); return this; }

    public TasksCommentsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksCommentsListRequest clear(String name) { put(name, null); return this; }
}
