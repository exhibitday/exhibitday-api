// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** PlaybookActivity record. */
public final class PlaybookActivity {
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("related_items") private List<RelatedItemLink> relatedItems;
    @JsonProperty("id") private Long id;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("title") private String title;
    @JsonProperty("description") private String description;
    @JsonProperty("activity_type_id") private Integer activityTypeId;
    @JsonProperty("activity_status_id") private Integer activityStatusId;
    @JsonProperty("our_role_id") private Integer ourRoleId;
    @JsonProperty("day_type_id") private Integer dayTypeId;
    @JsonProperty("day_number") private Integer dayNumber;
    @JsonProperty("is_all_day") private Boolean isAllDay;
    @JsonProperty("start_time") private String startTime;
    @JsonProperty("end_time") private String endTime;
    @JsonProperty("timezone") private String timezone;
    @JsonProperty("location") private String location;
    @JsonProperty("tagged_users") private List<UserReference> taggedUsers;
    @JsonProperty("created_by") private UserReference createdBy;
    @JsonProperty("booth_operations") private PlaybookBoothOperationFields boothOperations;
    @JsonProperty("meeting") private PlaybookMeetingFields meeting;
    @JsonProperty("presentation") private PlaybookPresentationFields presentation;
    @JsonProperty("networking") private PlaybookNetworkingFields networking;
    @JsonProperty("meal_break") private PlaybookMealBreakFields mealBreak;
    @JsonProperty("registration") private PlaybookRegistrationFields registration;
    @JsonProperty("special_event") private PlaybookSpecialEventFields specialEvent;
    @JsonProperty("planning") private PlaybookPlanningFields planning;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Can be null. */
    public List<RelatedItemLink> getRelatedItems() { return relatedItems; }

    public Long getId() { return id; }

    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    /** Can be null. */
    public String getTitle() { return title; }

    /** Can be null. */
    public String getDescription() { return description; }

    public Integer getActivityTypeId() { return activityTypeId; }

    public Integer getActivityStatusId() { return activityStatusId; }

    /** Can be null. */
    public Integer getOurRoleId() { return ourRoleId; }

    public Integer getDayTypeId() { return dayTypeId; }

    public Integer getDayNumber() { return dayNumber; }

    public Boolean getIsAllDay() { return isAllDay; }

    /** Can be null. */
    public String getStartTime() { return startTime; }

    /** Can be null. */
    public String getEndTime() { return endTime; }

    /** Can be null. */
    public String getTimezone() { return timezone; }

    /** Can be null. */
    public String getLocation() { return location; }

    /** Can be null. */
    public List<UserReference> getTaggedUsers() { return taggedUsers; }

    /** Can be null. */
    public UserReference getCreatedBy() { return createdBy; }

    /** Can be null. */
    public PlaybookBoothOperationFields getBoothOperations() { return boothOperations; }

    /** Can be null. */
    public PlaybookMeetingFields getMeeting() { return meeting; }

    /** Can be null. */
    public PlaybookPresentationFields getPresentation() { return presentation; }

    /** Can be null. */
    public PlaybookNetworkingFields getNetworking() { return networking; }

    /** Can be null. */
    public PlaybookMealBreakFields getMealBreak() { return mealBreak; }

    /** Can be null. */
    public PlaybookRegistrationFields getRegistration() { return registration; }

    /** Can be null. */
    public PlaybookSpecialEventFields getSpecialEvent() { return specialEvent; }

    /** Can be null. */
    public PlaybookPlanningFields getPlanning() { return planning; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
