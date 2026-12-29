// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Task record. */
public final class Task {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_task_section_id") private Long eventTaskSectionId;
    @JsonProperty("event_task_section") private String eventTaskSection;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("name") private String name;
    @JsonProperty("due_date") private String dueDate;
    @JsonProperty("assignee") private UserReference assignee;
    @JsonProperty("assigned_by") private UserReference assignedBy;
    @JsonProperty("contributors") private List<UserReference> contributors;
    @JsonProperty("is_completed") private Boolean isCompleted;
    @JsonProperty("task_completed_timestamp") private String taskCompletedTimestamp;
    @JsonProperty("task_completed_by") private UserReference taskCompletedBy;
    @JsonProperty("details") private String details;
    @JsonProperty("comments") private List<TaskCommentReference> comments;
    @JsonProperty("event") private EventReference event;
    @JsonProperty("task_created_by") private UserReference taskCreatedBy;
    @JsonProperty("task_created_timestamp") private String taskCreatedTimestamp;
    @JsonProperty("task_last_update_timestamp") private String taskLastUpdateTimestamp;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public Long getEventTaskSectionId() { return eventTaskSectionId; }

    /** Can be null. */
    public String getEventTaskSection() { return eventTaskSection; }

    public Integer getDisplayRank() { return displayRank; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getDueDate() { return dueDate; }

    /** Can be null. */
    public UserReference getAssignee() { return assignee; }

    /** Can be null. */
    public UserReference getAssignedBy() { return assignedBy; }

    /** Can be null. */
    public List<UserReference> getContributors() { return contributors; }

    public Boolean getIsCompleted() { return isCompleted; }

    /** Can be null. */
    public String getTaskCompletedTimestamp() { return taskCompletedTimestamp; }

    /** Can be null. */
    public UserReference getTaskCompletedBy() { return taskCompletedBy; }

    /** Can be null. */
    public String getDetails() { return details; }

    /** Can be null. */
    public List<TaskCommentReference> getComments() { return comments; }

    /** Can be null. */
    public EventReference getEvent() { return event; }

    /** Can be null. */
    public UserReference getTaskCreatedBy() { return taskCreatedBy; }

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

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
