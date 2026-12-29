// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TaskReference record. */
public final class TaskReference {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("event_task_section_id") private Long eventTaskSectionId;
    @JsonProperty("event_task_section") private String eventTaskSection;
    @JsonProperty("display_rank") private Integer displayRank;
    @JsonProperty("name") private String name;
    @JsonProperty("due_date") private String dueDate;
    @JsonProperty("assignee") private UserReference assignee;
    @JsonProperty("is_completed") private Boolean isCompleted;
    @JsonProperty("task_completed_timestamp") private String taskCompletedTimestamp;
    @JsonProperty("task_created_timestamp") private String taskCreatedTimestamp;
    @JsonProperty("task_last_update_timestamp") private String taskLastUpdateTimestamp;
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

    public Boolean getIsCompleted() { return isCompleted; }

    /** Can be null. */
    public String getTaskCompletedTimestamp() { return taskCompletedTimestamp; }

    public String getTaskCreatedTimestamp() { return taskCreatedTimestamp; }

    public String getTaskLastUpdateTimestamp() { return taskLastUpdateTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
