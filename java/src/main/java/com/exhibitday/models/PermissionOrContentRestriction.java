// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** PermissionOrContentRestriction record. */
public final class PermissionOrContentRestriction {
    @JsonProperty("type") private String type;
    @JsonProperty("permission_id") private Integer permissionId;
    @JsonProperty("content_restriction") private String contentRestriction;
    @JsonProperty("name") private String name;
    @JsonProperty("requires_permission_ids") private List<Integer> requiresPermissionIds;
    @JsonProperty("allowed_with_permission_ids") private List<Integer> allowedWithPermissionIds;
    @JsonProperty("turns_on") private List<String> turnsOn;
    @JsonProperty("roles") private List<AccessRoleOption> roles;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getType() { return type; }

    /** Can be null. */
    public Integer getPermissionId() { return permissionId; }

    /** Can be null. */
    public String getContentRestriction() { return contentRestriction; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public List<Integer> getRequiresPermissionIds() { return requiresPermissionIds; }

    /** Can be null. */
    public List<Integer> getAllowedWithPermissionIds() { return allowedWithPermissionIds; }

    /** Can be null. */
    public List<String> getTurnsOn() { return turnsOn; }

    /** Can be null. */
    public List<AccessRoleOption> getRoles() { return roles; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
