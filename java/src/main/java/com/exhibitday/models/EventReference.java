// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** EventReference record. */
public final class EventReference {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("name") private String name;
    @JsonProperty("start_date") private String startDate;
    @JsonProperty("end_date") private String endDate;
    @JsonProperty("participation_type_id") private Integer participationTypeId;
    @JsonProperty("participation_type") private String participationType;
    @JsonProperty("format_id") private Integer formatId;
    @JsonProperty("format") private String format;
    @JsonProperty("event_created_timestamp") private String eventCreatedTimestamp;
    @JsonProperty("event_last_update_timestamp") private String eventLastUpdateTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getStartDate() { return startDate; }

    /** Can be null. */
    public String getEndDate() { return endDate; }

    public Integer getParticipationTypeId() { return participationTypeId; }

    /** Can be null. */
    public String getParticipationType() { return participationType; }

    public Integer getFormatId() { return formatId; }

    /** Can be null. */
    public String getFormat() { return format; }

    /** Can be null. */
    public String getEventCreatedTimestamp() { return eventCreatedTimestamp; }

    public String getEventLastUpdateTimestamp() { return eventLastUpdateTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
