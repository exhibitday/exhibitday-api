// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** ObjectiveEntry record. */
public final class ObjectiveEntry {
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("objective_type_id") private Integer objectiveTypeId;
    @JsonProperty("objective_type") private String objectiveType;
    @JsonProperty("name") private String name;
    @JsonProperty("importance_id") private Integer importanceId;
    @JsonProperty("importance") private String importance;
    @JsonProperty("achievement_rating") private Integer achievementRating;
    @JsonProperty("objective_created_timestamp") private String objectiveCreatedTimestamp;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    public Integer getObjectiveTypeId() { return objectiveTypeId; }

    /** Can be null. */
    public String getObjectiveType() { return objectiveType; }

    /** Can be null. */
    public String getName() { return name; }

    public Integer getImportanceId() { return importanceId; }

    /** Can be null. */
    public String getImportance() { return importance; }

    /** Can be null. */
    public Integer getAchievementRating() { return achievementRating; }

    public String getObjectiveCreatedTimestamp() { return objectiveCreatedTimestamp; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
