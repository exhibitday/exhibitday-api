// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** User record. */
public final class User {
    @JsonProperty("id") private String id;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("type") private String type;
    @JsonProperty("role") private String role;
    @JsonProperty("can_have_tasks_assigned") private Boolean canHaveTasksAssigned;
    @JsonProperty("display_name") private String displayName;
    @JsonProperty("last_name") private String lastName;
    @JsonProperty("first_name") private String firstName;
    @JsonProperty("email") private String email;
    @JsonProperty("phone_number") private String phoneNumber;
    @JsonProperty("organization") private String organization;
    @JsonProperty("title") private String title;
    @JsonProperty("admin_notes") private String adminNotes;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getId() { return id; }

    /** The person's profile page in ExhibitDay (null when there is no person to open, for example API attribution). Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public String getType() { return type; }

    /** Can be null. */
    public String getRole() { return role; }

    public Boolean getCanHaveTasksAssigned() { return canHaveTasksAssigned; }

    /** Can be null. */
    public String getDisplayName() { return displayName; }

    /** Can be null. */
    public String getLastName() { return lastName; }

    /** Can be null. */
    public String getFirstName() { return firstName; }

    /** Can be null. */
    public String getEmail() { return email; }

    /** Can be null. */
    public String getPhoneNumber() { return phoneNumber; }

    /** Can be null. */
    public String getOrganization() { return organization; }

    /** Can be null. */
    public String getTitle() { return title; }

    /** Can be null. */
    public String getAdminNotes() { return adminNotes; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
