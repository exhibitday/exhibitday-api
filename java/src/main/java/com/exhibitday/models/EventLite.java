// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** EventLite record. */
public final class EventLite {
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("name") private String name;
    @JsonProperty("start_date") private String startDate;
    @JsonProperty("end_date") private String endDate;
    @JsonProperty("participation_type_id") private Integer participationTypeId;
    @JsonProperty("participation_type") private String participationType;
    @JsonProperty("format_id") private Integer formatId;
    @JsonProperty("format") private String format;
    @JsonProperty("star_rating") private Integer starRating;
    @JsonProperty("event_created_timestamp") private String eventCreatedTimestamp;
    @JsonProperty("event_last_update_timestamp") private String eventLastUpdateTimestamp;
    @JsonProperty("integration_metadata_field_1") private String integrationMetadataField1;
    @JsonProperty("integration_metadata_field_2") private String integrationMetadataField2;
    @JsonProperty("integration_metadata_field_3") private String integrationMetadataField3;
    @JsonProperty("integration_metadata_field_4") private String integrationMetadataField4;
    @JsonProperty("integration_metadata_field_5") private String integrationMetadataField5;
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

    public Integer getStarRating() { return starRating; }

    /** Can be null. */
    public String getEventCreatedTimestamp() { return eventCreatedTimestamp; }

    public String getEventLastUpdateTimestamp() { return eventLastUpdateTimestamp; }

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
