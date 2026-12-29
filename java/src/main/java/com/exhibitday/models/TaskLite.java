// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TaskLite record. */
public final class TaskLite {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("name") private String name;
    @JsonProperty("due_date") private String dueDate;
    @JsonProperty("assignee_user_id") private String assigneeUserId;
    @JsonProperty("assignee_display_name") private String assigneeDisplayName;
    @JsonProperty("is_completed") private Boolean isCompleted;
    @JsonProperty("task_completed_timestamp_est") private String taskCompletedTimestampEst;
    @JsonProperty("task_completed_by_user_id") private String taskCompletedByUserId;
    @JsonProperty("event") private EventReference event;
    @JsonProperty("task_created_by_user_id") private String taskCreatedByUserId;
    @JsonProperty("task_created_timestamp") private String taskCreatedTimestamp;
    @JsonProperty("task_last_update_timestamp") private String taskLastUpdateTimestamp;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Integer getDisplayRank() { return displayRank; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDueDate() { return dueDate; }

    /** Can be null. */
    public String getAssigneeUserId() { return assigneeUserId; }

    /** Can be null. */
    public String getAssigneeDisplayName() { return assigneeDisplayName; }

    public Boolean getIsCompleted() { return isCompleted; }

    /** Can be null. */
    public String getTaskCompletedTimestampEst() { return taskCompletedTimestampEst; }

    /** Can be null. */
    public String getTaskCompletedByUserId() { return taskCompletedByUserId; }

    /** Can be null. */
    public EventReference getEvent() { return event; }

    /** Can be null. */
    public String getTaskCreatedByUserId() { return taskCreatedByUserId; }

    public String getTaskCreatedTimestamp() { return taskCreatedTimestamp; }

    public String getTaskLastUpdateTimestamp() { return taskLastUpdateTimestamp; }

    /** Can be null. */
    public String getIntegrationMetadataField1() { return integrationMetadataField1; }

    /** Can be null. */
    public String getIntegrationMetadataField2() { return integrationMetadataField2; }

    /** Can be null. */
    public String getIntegrationMetadataField3() { return integrationMetadataField3; }

    /** Can be null. */
    public String getIntegrationMetadataField4() { return integrationMetadataField4; }

    /** Can be null. */
    public String getIntegrationMetadataField5() { return integrationMetadataField5; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
