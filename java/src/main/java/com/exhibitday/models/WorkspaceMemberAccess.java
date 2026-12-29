// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** WorkspaceMemberAccess record. */
public final class WorkspaceMemberAccess {
    @JsonProperty("is_customization_available") private Boolean isCustomizationAvailable;
    @JsonProperty("grants") private List<WorkspacePermission> grants;
    @JsonProperty("content_restrictions") private WorkspaceContentRestrictions contentRestrictions;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Boolean getIsCustomizationAvailable() { return isCustomizationAvailable; }

    /** Can be null. */
    public List<WorkspacePermission> getGrants() { return grants; }

    /** Can be null. */
    public WorkspaceContentRestrictions getContentRestrictions() { return contentRestrictions; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
