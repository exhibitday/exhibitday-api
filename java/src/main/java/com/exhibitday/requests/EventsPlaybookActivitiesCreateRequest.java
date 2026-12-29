// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.util.List;

/** Values for events.playbookActivities.create. */
public final class EventsPlaybookActivitiesCreateRequest extends RequestValues {
    /** Required. The ID of the Event in your workspace. */
    public EventsPlaybookActivitiesCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsPlaybookActivitiesCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. A short title for the scheduled activity, up to 500 characters. This is required on create and cannot be cleared. */
    public EventsPlaybookActivitiesCreateRequest title(String value) { put("title", value); return this; }

    /** Required. Where the scheduled day falls relative to the Event. Required when adding an activity; combine it with day_number and choose a day currently available in the Event's Playbook. All Pages is a display choice and cannot be saved. */
    public EventsPlaybookActivitiesCreateRequest dayTypeId(Long value) { put("day_type_id", value); return this; }

    public EventsPlaybookActivitiesCreateRequest dayTypeId(long value) { put("day_type_id", value); return this; }

    /** Required. The positive day number within the selected day type. New activities and day changes must use a day available in this event's Playbook. An existing activity may keep its own older unresolved day while you edit other fields. */
    public EventsPlaybookActivitiesCreateRequest dayNumber(BigDecimal value) { put("day_number", value); return this; }

    /** Accepts plain text; line breaks are retained. The saved text and its representation in the ExhibitDay editor must each fit within 30,000 characters, including formatting and encoded characters. Older text over the limit may be kept or shortened, but cannot grow. */
    public EventsPlaybookActivitiesCreateRequest description(String value) { put("description", value); return this; }

    /** The activity location, up to 200 characters. */
    public EventsPlaybookActivitiesCreateRequest location(String value) { put("location", value); return this; }

    /** The time-zone label displayed beside the activity's times, up to 20 characters. This does not convert the clock readings. All-day activities clear this label. */
    public EventsPlaybookActivitiesCreateRequest timezone(String value) { put("timezone", value); return this; }

    /** Use an id from GET /v1/references/playbook_activity_types. The default on create is General — Other (1). */
    public EventsPlaybookActivitiesCreateRequest activityTypeId(Long value) { put("activity_type_id", value); return this; }

    public EventsPlaybookActivitiesCreateRequest activityTypeId(long value) { put("activity_type_id", value); return this; }

    /** Whether the activity is Confirmed (1), Tentative (2) or Canceled (3). The default on create is Confirmed. This is independent of proposal, registration and payment statuses. */
    public EventsPlaybookActivitiesCreateRequest activityStatusId(Long value) { put("activity_status_id", value); return this; }

    public EventsPlaybookActivitiesCreateRequest activityStatusId(long value) { put("activity_status_id", value); return this; }

    /** Your team's role in the activity. The available choices depend on the activity type. Omit to use that type's default. A supplied role that does not apply, including null, becomes the type's default; types with no role store no role. */
    public EventsPlaybookActivitiesCreateRequest ourRoleId(Long value) { put("our_role_id", value); return this; }

    public EventsPlaybookActivitiesCreateRequest ourRoleId(long value) { put("our_role_id", value); return this; }

    /** Use true for an all-day activity, or false for a specific start and end time. The default on create is true. All-day activities have no start time, end time or time zone. */
    public EventsPlaybookActivitiesCreateRequest isAllDay(Boolean value) { put("is_all_day", value); return this; }

    /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
    public EventsPlaybookActivitiesCreateRequest startTime(String value) { put("start_time", value); return this; }

    /** A time of day, such as 09:30 or 2:30 PM, without a date or UTC offset. A specific-time activity needs both times. An end before the start is swapped with the start; it does not create an overnight activity. */
    public EventsPlaybookActivitiesCreateRequest endTime(String value) { put("end_time", value); return this; }

    /** The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest boothOperations(EventsPlaybookActivitiesBoothOperationsInput value) { put("booth_operations", value); return this; }

    /** The Meeting fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest meeting(EventsPlaybookActivitiesMeetingInput value) { put("meeting", value); return this; }

    /** The Presentation fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest presentation(EventsPlaybookActivitiesPresentationInput value) { put("presentation", value); return this; }

    /** The Networking fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest networking(EventsPlaybookActivitiesNetworkingInput value) { put("networking", value); return this; }

    /** The Meal Break fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest mealBreak(EventsPlaybookActivitiesMealBreakInput value) { put("meal_break", value); return this; }

    /** The Registration fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest registration(EventsPlaybookActivitiesRegistrationInput value) { put("registration", value); return this; }

    /** The Special Event fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest specialEvent(EventsPlaybookActivitiesSpecialEventInput value) { put("special_event", value); return this; }

    /** The Planning fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
    public EventsPlaybookActivitiesCreateRequest planning(EventsPlaybookActivitiesPlanningInput value) { put("planning", value); return this; }

    /** The full list of people tagged in this activity, as an array of unique user IDs from your workspace's active users and resources. Omit it to keep the current people; null or [] removes all tags. Existing tags keep their notification state. */
    public EventsPlaybookActivitiesCreateRequest taggedUserIds(List<String> value) { put("tagged_user_ids", value); return this; }

    /** Whether newly tagged people may receive the usual assignment email. Omit this option or leave it blank for true. Send false to suppress the new notifications from this request. Existing tags keep their notification state; this option does not resend or cancel earlier notifications. */
    public EventsPlaybookActivitiesCreateRequest notifyTaggedUsers(Boolean value) { put("notify_tagged_users", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesCreateRequest clear(String name) { put(name, null); return this; }
}
