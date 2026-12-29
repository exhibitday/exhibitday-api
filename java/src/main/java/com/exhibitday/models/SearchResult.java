// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** SearchResult record. */
public final class SearchResult {
    @JsonProperty("record_type") private String recordType;
    @JsonProperty("matched_on") private String matchedOn;
    @JsonProperty("api_url") private String apiUrl;
    @JsonProperty("event") private EventLite event;
    @JsonProperty("task") private TaskLite task;
    @JsonProperty("asset") private AssetLite asset;
    @JsonProperty("user") private UserReference user;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getRecordType() { return recordType; }

    /** Can be null. */
    public String getMatchedOn() { return matchedOn; }

    /** Can be null. */
    public String getApiUrl() { return apiUrl; }

    /** Can be null. */
    public EventLite getEvent() { return event; }

    /** Can be null. */
    public TaskLite getTask() { return task; }

    /** Can be null. */
    public AssetLite getAsset() { return asset; }

    /** Can be null. */
    public UserReference getUser() { return user; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
