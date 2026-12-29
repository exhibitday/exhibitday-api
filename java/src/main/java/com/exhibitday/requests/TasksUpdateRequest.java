// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;
import java.util.List;

/** Values for tasks.update. */
public final class TasksUpdateRequest extends RequestValues {
    /** Required. The Id of the task you would like to update. */
    public TasksUpdateRequest id(Long value) { put("id", value); return this; }

    public TasksUpdateRequest id(long value) { put("id", value); return this; }

    /** The name/short description of the task. */
    public TasksUpdateRequest name(String value) { put("name", value); return this; }

    /** The id of the event you would like to move the task to. To make it a general task (one that is not under any event), pass in null. A moved task is placed at the top of its new task list and taken out of its task section; to place it under one of the new event's task sections, also pass in task_section_id. */
    public TasksUpdateRequest eventId(Long value) { put("event_id", value); return this; }

    public TasksUpdateRequest eventId(long value) { put("event_id", value); return this; }

    /** The id of the event task section that the task should be placed under. If you don't want to place/categorize the task under a specific event task section, pass in the value "null" for this parameter. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint. */
    public TasksUpdateRequest taskSectionId(Long value) { put("task_section_id", value); return this; }

    public TasksUpdateRequest taskSectionId(long value) { put("task_section_id", value); return this; }

    /** Whether the task is complete. Use true or false. Omission or a blank value leaves its completion status unchanged. */
    public TasksUpdateRequest isCompleted(Boolean value) { put("is_completed", value); return this; }

    /** Task due date in YYYY-MM-DD format. To remove the due date, pass in null (JSON null or the string "null"). Omit this parameter, or pass in an empty value, to leave the due date unchanged. */
    public TasksUpdateRequest dueDate(String value) { put("due_date", value); return this; }

    /** Task due date in YYYY-MM-DD format. To remove the due date, pass in null (JSON null or the string "null"). Omit this parameter, or pass in an empty value, to leave the due date unchanged. */
    public TasksUpdateRequest dueDate(LocalDate value) { put("due_date", value); return this; }

    /** The User Id of the user you would like to assign the task to. If you want the task to be unassigned, pass in the value "null" for this parameter. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment. */
    public TasksUpdateRequest assigneeUserId(String value) { put("assignee_user_id", value); return this; }

    /** The complete list of contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Sending it replaces the current contributors; [] or null removes them all. */
    public TasksUpdateRequest contributorUserIds(List<String> value) { put("contributor_user_ids", value); return this; }

    /** People to add as contributors (tagged users) of this task, keeping its current contributors: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID (GET /v1/references/users_and_resources lists the user IDs). In form or query requests, send the array as text. */
    public TasksUpdateRequest addContributorUserIds(List<String> value) { put("add_contributor_user_ids", value); return this; }

    /** Contributors (tagged users) to remove from this task, keeping the others: a JSON array of unique user IDs, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. The same ID twice, in any letter case, is refused. */
    public TasksUpdateRequest removeContributorUserIds(List<String> value) { put("remove_contributor_user_ids", value); return this; }

    /** Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `&lt;br/&gt;` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting. */
    public TasksUpdateRequest details(String value) { put("details", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksUpdateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksUpdateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksUpdateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksUpdateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksUpdateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public TasksUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksUpdateRequest clear(String name) { put(name, null); return this; }
}
