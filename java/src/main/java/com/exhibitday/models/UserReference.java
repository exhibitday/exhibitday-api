// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** UserReference record. */
public final class UserReference {
    @JsonProperty("id") private String id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("first_name") private String firstName;
    @JsonProperty("last_name") private String lastName;
    @JsonProperty("display_name") private String displayName;
    @JsonProperty("email") private String email;
    @JsonProperty("type") private String type;
    @JsonProperty("workspace_role") private String workspaceRole;
    @JsonProperty("is_active") private Boolean isActive;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getId() { return id; }

    /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getFirstName() { return firstName; }

    /** Can be null. */
    public String getLastName() { return lastName; }

    /** Can be null. */
    public String getDisplayName() { return displayName; }

    /** Can be null. */
    public String getEmail() { return email; }

    /** Can be null. */
    public String getType() { return type; }

    /** Can be null. */
    public String getWorkspaceRole() { return workspaceRole; }

    /** Can be null. */
    public Boolean getIsActive() { return isActive; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
