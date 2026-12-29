// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceContentRestrictions record. */
public final class WorkspaceContentRestrictions {
    @JsonProperty("only_my_events") private Boolean onlyMyEvents;
    @JsonProperty("only_my_travel") private Boolean onlyMyTravel;
    @JsonProperty("only_my_playbook") private Boolean onlyMyPlaybook;
    @JsonProperty("only_my_activity") private Boolean onlyMyActivity;
    @JsonProperty("only_accessible_related_items") private Boolean onlyAccessibleRelatedItems;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Boolean getOnlyMyEvents() { return onlyMyEvents; }

    public Boolean getOnlyMyTravel() { return onlyMyTravel; }

    public Boolean getOnlyMyPlaybook() { return onlyMyPlaybook; }

    public Boolean getOnlyMyActivity() { return onlyMyActivity; }

    public Boolean getOnlyAccessibleRelatedItems() { return onlyAccessibleRelatedItems; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
