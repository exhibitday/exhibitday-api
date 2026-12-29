// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceInvitation record. */
public final class WorkspaceInvitation {
    @JsonProperty("id") private Long id;
    @JsonProperty("email") private String email;
    @JsonProperty("status_id") private Integer statusId;
    @JsonProperty("status") private String status;
    @JsonProperty("workspace_role_id") private Integer workspaceRoleId;
    @JsonProperty("workspace_role") private String workspaceRole;
    @JsonProperty("invited_by") private UserReference invitedBy;
    @JsonProperty("invitation_created_timestamp") private String invitationCreatedTimestamp;
    @JsonProperty("invitation_accepted_timestamp") private String invitationAcceptedTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public String getEmail() { return email; }

    public Integer getStatusId() { return statusId; }

    /** Can be null. */
    public String getStatus() { return status; }

    public Integer getWorkspaceRoleId() { return workspaceRoleId; }

    /** Can be null. */
    public String getWorkspaceRole() { return workspaceRole; }

    /** Can be null. */
    public UserReference getInvitedBy() { return invitedBy; }

    /** Can be null. */
    public String getInvitationCreatedTimestamp() { return invitationCreatedTimestamp; }

    /** Can be null. */
    public String getInvitationAcceptedTimestamp() { return invitationAcceptedTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
