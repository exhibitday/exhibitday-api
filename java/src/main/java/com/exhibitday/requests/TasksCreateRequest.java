// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;
import java.util.List;

/** Values for tasks.create. */
public final class TasksCreateRequest extends RequestValues {
    /** Required. The name/short description of the task. */
    public TasksCreateRequest name(String value) { put("name", value); return this; }

    /** The id of the event you would like to add the task under. If this value is not provided, the task will be added as a general (non-event-specific) task in your workspace (under the main Task Board). */
    public TasksCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public TasksCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** The id of the event task section that the task should be placed under. Leave this value blank if you don't want to place/categorize the task under a specific event task section. Note: you can get a list of available Task Section Ids for a given event using the /v1/events/info endpoint. */
    public TasksCreateRequest taskSectionId(Long value) { put("task_section_id", value); return this; }

    public TasksCreateRequest taskSectionId(long value) { put("task_section_id", value); return this; }

    /** Whether the task is complete. Use true or false. If omitted or blank, the default is false. */
    public TasksCreateRequest isCompleted(Boolean value) { put("is_completed", value); return this; }

    /** Task due date (format: YYYY-MM-DD). */
    public TasksCreateRequest dueDate(String value) { put("due_date", value); return this; }

    /** Task due date (format: YYYY-MM-DD). */
    public TasksCreateRequest dueDate(LocalDate value) { put("due_date", value); return this; }

    /** The id of the user you would like to assign the task to. If you want the task to be unassigned, leave the value for this parameter blank. Use `GET /v1/references/users_and_resources` to find a workspace user ID. The `can_have_tasks_assigned` field is `true` for users eligible for assignment. */
    public TasksCreateRequest assigneeUserId(String value) { put("assignee_user_id", value); return this; }

    /** The contributors (tagged users) for this task: a JSON array of unique user IDs from your workspace, for example ["user-id","other-user-id"], or one user ID. In form or query requests, send the array as text. Each ID must be a user who can be assigned tasks. */
    public TasksCreateRequest contributorUserIds(List<String> value) { put("contributor_user_ids", value); return this; }

    /** Task details as plain text, with line breaks. HTML tags are removed. GET returns the details as stored HTML. Convert `&lt;br/&gt;` to line breaks and decode HTML entities before comparing or resubmitting. Resubmitting rich text from the web app keeps its text but loses its formatting. */
    public TasksCreateRequest details(String value) { put("details", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksCreateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksCreateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksCreateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksCreateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** This is an integration-specific text field only accessible via the ExhibitDay API. This field can be used to store whatever metadata or information you'd like about a particular task. For example, you can use it to store the "external id" of the task (from another system you're integrating with). */
    public TasksCreateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public TasksCreateRequest clear(String name) { put(name, null); return this; }
}
