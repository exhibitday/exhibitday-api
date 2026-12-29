// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TaskComment record. */
public final class TaskComment {
    @JsonProperty("id") private Long id;
    @JsonProperty("comment") private String comment;
    @JsonProperty("comment_created_timestamp") private String commentCreatedTimestamp;
    @JsonProperty("comment_last_update_timestamp") private String commentLastUpdateTimestamp;
    @JsonProperty("commenter") private UserReference commenter;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("task_id") private Long taskId;
    @JsonProperty("task") private TaskReference task;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public String getComment() { return comment; }

    public String getCommentCreatedTimestamp() { return commentCreatedTimestamp; }

    public String getCommentLastUpdateTimestamp() { return commentLastUpdateTimestamp; }

    /** Can be null. */
    public UserReference getCommenter() { return commenter; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public Long getTaskId() { return taskId; }

    /** Can be null. */
    public TaskReference getTask() { return task; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
