// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AccessRoleOption record. */
public final class AccessRoleOption {
    @JsonProperty("workspace_role_id") private Integer workspaceRoleId;
    @JsonProperty("workspace_role") private String workspaceRole;
    @JsonProperty("can_be_set") private Boolean canBeSet;
    @JsonProperty("default") private String defaultValue;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Integer getWorkspaceRoleId() { return workspaceRoleId; }

    /** Can be null. */
    public String getWorkspaceRole() { return workspaceRole; }

    public Boolean getCanBeSet() { return canBeSet; }

    /** Can be null. */
    public String getDefault() { return defaultValue; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
