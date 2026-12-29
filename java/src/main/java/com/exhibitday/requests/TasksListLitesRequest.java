// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;
import java.util.List;

/** Values for tasks.listLites. */
public final class TasksListLitesRequest extends RequestValues {
    /** Only include tasks from this given event. */
    public TasksListLitesRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public TasksListLitesRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Only include general tasks (tasks on the main task board that do not belong to a particular event). Note: this filter cannot be used in conjunction with the filter_by_event_id filter. */
    public TasksListLitesRequest filterByGeneralTasksOnly(Boolean value) { put("filter_by_general_tasks_only", value); return this; }

    /** If you pass in the value "true" for this parameter, the result will only include tasks that are NOT marked as Completed. */
    public TasksListLitesRequest filterByIncompleteOnly(Boolean value) { put("filter_by_incomplete_only", value); return this; }

    /** If you pass in the value "true" for this parameter, the result will only include tasks that are marked as Completed. */
    public TasksListLitesRequest filterByCompletedOnly(Boolean value) { put("filter_by_completed_only", value); return this; }

    /** Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
    public TasksListLitesRequest filterByCompletedDateGreaterThanOrEqualTo(String value) { put("filter_by_completed_date_greater_than_or_equal_to", value); return this; }

    /** Only include completed tasks that were completed on or after this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
    public TasksListLitesRequest filterByCompletedDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_completed_date_greater_than_or_equal_to", value); return this; }

    /** Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
    public TasksListLitesRequest filterByCompletedDateSmallerThanOrEqualTo(String value) { put("filter_by_completed_date_smaller_than_or_equal_to", value); return this; }

    /** Only include completed tasks that were completed on or before this date (the completion day in your workspace's time zone). Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). Tasks that are not completed are left out. */
    public TasksListLitesRequest filterByCompletedDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_completed_date_smaller_than_or_equal_to", value); return this; }

    /** If you pass in the value "true" for this parameter, the result will only include tasks that do not have a due date set. */
    public TasksListLitesRequest filterByNoDueDate(Boolean value) { put("filter_by_no_due_date", value); return this; }

    /** Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
    public TasksListLitesRequest filterByDueDateGreaterThanOrEqualTo(String value) { put("filter_by_due_date_greater_than_or_equal_to", value); return this; }

    /** Only include tasks that have a due date greater than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
    public TasksListLitesRequest filterByDueDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_due_date_greater_than_or_equal_to", value); return this; }

    /** Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
    public TasksListLitesRequest filterByDueDateSmallerThanOrEqualTo(String value) { put("filter_by_due_date_smaller_than_or_equal_to", value); return this; }

    /** Only include tasks that have a due date smaller than or equal to the value passed in for this filter parameter. Use this date format: YYYY-MM-DD. You can also pass in "today", "yesterday" or "tomorrow" (based on your workspace's time zone). */
    public TasksListLitesRequest filterByDueDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_due_date_smaller_than_or_equal_to", value); return this; }

    /** Only include tasks that have an assignee. Unassigned tasks will get excluded. */
    public TasksListLitesRequest filterByHasAssignee(Boolean value) { put("filter_by_has_assignee", value); return this; }

    /** Only include tasks that are assigned to this user. You can get a list of UserIds in your workspace from the /v1/references/users_and_resources endpoint. Note: If you want to retrieve the tasks that are unassigned, include this parameter and pass in the word "null" as the value for it. */
    public TasksListLitesRequest filterByAssigneeUserId(String value) { put("filter_by_assignee_user_id", value); return this; }

    /** Only include Tasks whose name contains this text. For example, send order to find every Task with the word order in its name. Letter case, accents and spaces before or after your text are ignored, and %, _ and [ match themselves (they are not wildcards). */
    public TasksListLitesRequest filterByTaskNameContainsText(String value) { put("filter_by_task_name_contains_text", value); return this; }

    /** Only include Tasks whose details contain this text. Details are saved as formatted text (HTML), so the search also looks inside formatting: common codes such as curly apostrophes, &amp;amp */
    public TasksListLitesRequest filterByTaskDetailsContainsText(String value) { put("filter_by_task_details_contains_text", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public TasksListLitesRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Only include tasks that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public TasksListLitesRequest filterByIntegrationMetadataField1(String value) { put("filter_by_integration_metadata_field_1", value); return this; }

    /** Only include tasks that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public TasksListLitesRequest filterByIntegrationMetadataField2(String value) { put("filter_by_integration_metadata_field_2", value); return this; }

    /** Only include tasks that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public TasksListLitesRequest filterByIntegrationMetadataField3(String value) { put("filter_by_integration_metadata_field_3", value); return this; }

    /** Only include tasks that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public TasksListLitesRequest filterByIntegrationMetadataField4(String value) { put("filter_by_integration_metadata_field_4", value); return this; }

    /** Only include tasks that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: A task's integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public TasksListLitesRequest filterByIntegrationMetadataField5(String value) { put("filter_by_integration_metadata_field_5", value); return this; }

    /** Set to `true` to include the comments for each full Task. This increases response size and can slow the request. Task Lite results never include comments. */
    public TasksListLitesRequest hydrateTaskComments(Boolean value) { put("hydrate_task_comments", value); return this; }

    /** Only return Tasks with these contributors. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no contributor filter. Duplicate IDs collapse. */
    public TasksListLitesRequest filterByContributorUserIds(List<String> value) { put("filter_by_contributor_user_ids", value); return this; }

    /** How to match the selected contributors. Omit or leave blank to return Tasks with at least one selected contributor (the default), or require every selected contributor; Tasks can have other contributors too. This combines with the other filters before counting and paging. */
    public TasksListLitesRequest filterByContributorUserIdsMatchType(String value) { put("filter_by_contributor_user_ids_match_type", value); return this; }

    /** Only include the tasks that were completed by this user. Use the user's id from /v1/references/users_and_resources. You can only pass in one id. */
    public TasksListLitesRequest filterByCompleterUserId(String value) { put("filter_by_completer_user_id", value); return this; }

    /** Sorts Tasks by when they were created or last updated. Omit, or use an unrecognized value, to group Tasks by Event in Event start date order and retain their Task board order within each Event. */
    public TasksListLitesRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Only include tasks that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give task_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
    public TasksListLitesRequest filterByLastUpdateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_last_update_timestamp_greater_than_or_equal_to", value); return this; }

    /** The most tasks to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching task and has_more is true while more pages follow (the X-Total-Count header carries the total too). Without $limit, every matching task is returned. */
    public TasksListLitesRequest limit(Long value) { put("$limit", value); return this; }

    public TasksListLitesRequest limit(long value) { put("$limit", value); return this; }

    /** How many tasks to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of tasks you received to $offset. */
    public TasksListLitesRequest offset(Long value) { put("$offset", value); return this; }

    public TasksListLitesRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksListLitesRequest clear(String name) { put(name, null); return this; }
}
