// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** EventCopyResult record. */
public final class EventCopyResult {
    @JsonProperty("source_event_id") private Long sourceEventId;
    @JsonProperty("id") private Long id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("name") private String name;
    @JsonProperty("start_date") private String startDate;
    @JsonProperty("end_date") private String endDate;
    @JsonProperty("tasks_copied") private Integer tasksCopied;
    @JsonProperty("files_queued") private Integer filesQueued;
    @JsonProperty("files_skipped") private Integer filesSkipped;
    @JsonProperty("tasks") private List<CopiedEventTaskReference> tasks;
    @JsonProperty("files") private List<CopiedEventFileOutcome> files;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getSourceEventId() { return sourceEventId; }

    public Long getId() { return id; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getStartDate() { return startDate; }

    /** Can be null. */
    public String getEndDate() { return endDate; }

    public Integer getTasksCopied() { return tasksCopied; }

    public Integer getFilesQueued() { return filesQueued; }

    public Integer getFilesSkipped() { return filesSkipped; }

    /** Can be null. */
    public List<CopiedEventTaskReference> getTasks() { return tasks; }

    /** Can be null. */
    public List<CopiedEventFileOutcome> getFiles() { return files; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
