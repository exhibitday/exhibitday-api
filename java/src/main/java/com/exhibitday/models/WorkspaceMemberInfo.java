// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceMemberInfo record. */
public final class WorkspaceMemberInfo {
    @JsonProperty("id") private String id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("is_resource") private Boolean isResource;
    @JsonProperty("first_name") private String firstName;
    @JsonProperty("last_name") private String lastName;
    @JsonProperty("display_name") private String displayName;
    @JsonProperty("email") private String email;
    @JsonProperty("organization") private String organization;
    @JsonProperty("title") private String title;
    @JsonProperty("phone_number") private String phoneNumber;
    @JsonProperty("profile_photo_url") private String profilePhotoUrl;
    @JsonProperty("workspace_role_id") private Integer workspaceRoleId;
    @JsonProperty("workspace_role") private String workspaceRole;
    @JsonProperty("workspace_member_joined_timestamp") private String workspaceMemberJoinedTimestamp;
    @JsonProperty("permissions") private WorkspaceMemberAccess permissions;
    @JsonProperty("admin_notes") private String adminNotes;
    @JsonProperty("default_event_attendee_role") private WorkspaceDefaultAttendeeRole defaultEventAttendeeRole;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getId() { return id; }

    /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    public Boolean getIsResource() { return isResource; }

    /** Can be null. */
    public String getFirstName() { return firstName; }

    /** Can be null. */
    public String getLastName() { return lastName; }

    /** Can be null. */
    public String getDisplayName() { return displayName; }

    /** Can be null. */
    public String getEmail() { return email; }

    /** Can be null. */
    public String getOrganization() { return organization; }

    /** Can be null. */
    public String getTitle() { return title; }

    /** Can be null. */
    public String getPhoneNumber() { return phoneNumber; }

    /** Can be null. */
    public String getProfilePhotoUrl() { return profilePhotoUrl; }

    public Integer getWorkspaceRoleId() { return workspaceRoleId; }

    /** Can be null. */
    public String getWorkspaceRole() { return workspaceRole; }

    /** Can be null. */
    public String getWorkspaceMemberJoinedTimestamp() { return workspaceMemberJoinedTimestamp; }

    /** Can be null. */
    public WorkspaceMemberAccess getPermissions() { return permissions; }

    /** Can be null. */
    public String getAdminNotes() { return adminNotes; }

    /** Can be null. */
    public WorkspaceDefaultAttendeeRole getDefaultEventAttendeeRole() { return defaultEventAttendeeRole; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
