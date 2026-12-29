// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** WorkspaceInvitationInfo record. */
public final class WorkspaceInvitationInfo {
    @JsonProperty("id") private Long id;
    @JsonProperty("email") private String email;
    @JsonProperty("status_id") private Integer statusId;
    @JsonProperty("status") private String status;
    @JsonProperty("workspace_role_id") private Integer workspaceRoleId;
    @JsonProperty("workspace_role") private String workspaceRole;
    @JsonProperty("invited_by") private UserReference invitedBy;
    @JsonProperty("invitation_created_timestamp") private String invitationCreatedTimestamp;
    @JsonProperty("invitation_accepted_timestamp") private String invitationAcceptedTimestamp;
    @JsonProperty("permission_denials") private List<WorkspaceInvitationPermissionDenial> permissionDenials;
    @JsonProperty("content_restrictions") private WorkspaceContentRestrictions contentRestrictions;
    @JsonProperty("send_invitation_email") private Boolean sendInvitationEmail;
    @JsonProperty("record_revision") private String recordRevision;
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

    /** Can be null. */
    public List<WorkspaceInvitationPermissionDenial> getPermissionDenials() { return permissionDenials; }

    /** Can be null. */
    public WorkspaceContentRestrictions getContentRestrictions() { return contentRestrictions; }

    /** Can be null. */
    public Boolean getSendInvitationEmail() { return sendInvitationEmail; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
