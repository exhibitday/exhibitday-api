// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceLog record. */
public final class WorkspaceLog {
    @JsonProperty("id") private Long id;
    @JsonProperty("log_entry_created_timestamp") private String logEntryCreatedTimestamp;
    @JsonProperty("actor_user_id") private String actorUserId;
    @JsonProperty("actor_display_name") private String actorDisplayName;
    @JsonProperty("log_entry") private String logEntry;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("event_tab_id") private Integer eventTabId;
    @JsonProperty("task_id") private Long taskId;
    @JsonProperty("task_name") private String taskName;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("asset_name") private String assetName;
    @JsonProperty("storage_location_id") private Long storageLocationId;
    @JsonProperty("storage_location_name") private String storageLocationName;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public String getLogEntryCreatedTimestamp() { return logEntryCreatedTimestamp; }

    /** Can be null. */
    public String getActorUserId() { return actorUserId; }

    /** Can be null. */
    public String getActorDisplayName() { return actorDisplayName; }

    /** Can be null. */
    public String getLogEntry() { return logEntry; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    public Integer getEventTabId() { return eventTabId; }

    /** Can be null. */
    public Long getTaskId() { return taskId; }

    /** Can be null. */
    public String getTaskName() { return taskName; }

    /** Can be null. */
    public Long getAssetId() { return assetId; }

    /** Can be null. */
    public String getAssetName() { return assetName; }

    /** Can be null. */
    public Long getStorageLocationId() { return storageLocationId; }

    /** Can be null. */
    public String getStorageLocationName() { return storageLocationName; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
