// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.listLites. */
public final class EventsListLitesRequest extends RequestValues {
    /** Text to find anywhere in the Event name. */
    public EventsListLitesRequest filterByEventNameContainsText(String value) { put("filter_by_event_name_contains_text", value); return this; }

    /** Include Events that start on or after this date. */
    public EventsListLitesRequest filterByStartDateGreaterThanOrEqualTo(String value) { put("filter_by_start_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that start on or after this date. */
    public EventsListLitesRequest filterByStartDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_start_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that start on or before this date. */
    public EventsListLitesRequest filterByStartDateSmallerThanOrEqualTo(String value) { put("filter_by_start_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that start on or before this date. */
    public EventsListLitesRequest filterByStartDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_start_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that end on or after this date. */
    public EventsListLitesRequest filterByEndDateGreaterThanOrEqualTo(String value) { put("filter_by_end_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that end on or after this date. */
    public EventsListLitesRequest filterByEndDateGreaterThanOrEqualTo(LocalDate value) { put("filter_by_end_date_greater_than_or_equal_to", value); return this; }

    /** Include Events that end on or before this date. */
    public EventsListLitesRequest filterByEndDateSmallerThanOrEqualTo(String value) { put("filter_by_end_date_smaller_than_or_equal_to", value); return this; }

    /** Include Events that end on or before this date. */
    public EventsListLitesRequest filterByEndDateSmallerThanOrEqualTo(LocalDate value) { put("filter_by_end_date_smaller_than_or_equal_to", value); return this; }

    /** Only include Events with this Participation Status ID. */
    public EventsListLitesRequest filterByEventParticipationTypeId(Long value) { put("filter_by_event_participation_type_id", value); return this; }

    public EventsListLitesRequest filterByEventParticipationTypeId(long value) { put("filter_by_event_participation_type_id", value); return this; }

    /** Include Events with this format. Omit or leave blank to include all formats. You can also use a format name, such as `In-Person`. Spaces, hyphens and underscores in format names are ignored. */
    public EventsListLitesRequest filterByEventFormatId(Long value) { put("filter_by_event_format_id", value); return this; }

    public EventsListLitesRequest filterByEventFormatId(long value) { put("filter_by_event_format_id", value); return this; }

    /** Include Events with this star rating. Omit or leave blank to include all ratings. You can also use text such as `3 stars` or `3_star`. Hyphenated forms such as `3-star` return an input error. */
    public EventsListLitesRequest filterByEventStarRating(BigDecimal value) { put("filter_by_event_star_rating", value); return this; }

    /** Only include Events with this tag. */
    public EventsListLitesRequest filterByEventTag(String value) { put("filter_by_event_tag", value); return this; }

    /** Only include Events whose integration metadata field 1 matches this value. */
    public EventsListLitesRequest filterByIntegrationMetadataField1(String value) { put("filter_by_integration_metadata_field_1", value); return this; }

    /** Only include Events whose integration metadata field 2 matches this value. */
    public EventsListLitesRequest filterByIntegrationMetadataField2(String value) { put("filter_by_integration_metadata_field_2", value); return this; }

    /** Only include Events whose integration metadata field 3 matches this value. */
    public EventsListLitesRequest filterByIntegrationMetadataField3(String value) { put("filter_by_integration_metadata_field_3", value); return this; }

    /** Only include Events whose integration metadata field 4 matches this value. */
    public EventsListLitesRequest filterByIntegrationMetadataField4(String value) { put("filter_by_integration_metadata_field_4", value); return this; }

    /** Only include Events whose integration metadata field 5 matches this value. */
    public EventsListLitesRequest filterByIntegrationMetadataField5(String value) { put("filter_by_integration_metadata_field_5", value); return this; }

    /** Set to true to include each Event's Tasks. */
    public EventsListLitesRequest hydrateTasks(Boolean value) { put("hydrate_tasks", value); return this; }

    /** Set to true to include each Event's Task Sections. */
    public EventsListLitesRequest hydrateTaskSectionsList(Boolean value) { put("hydrate_task_sections_list", value); return this; }

    /** Set to true to include each Event's Misc. Expenses &amp; Credits. */
    public EventsListLitesRequest hydrateEventMiscExpensesAndCredits(Boolean value) { put("hydrate_event_misc_expenses_and_credits", value); return this; }

    /** Set to true to include the ROO score for each full Event. */
    public EventsListLitesRequest hydrateRooScore(Boolean value) { put("hydrate_roo_score", value); return this; }

    /** Set to true to include each Event's custom-field values. */
    public EventsListLitesRequest hydrateCustomFields(Boolean value) { put("hydrate_custom_fields", value); return this; }

    /** Only include the Event with this ID. */
    public EventsListLitesRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsListLitesRequest eventId(long value) { put("event_id", value); return this; }

    /** Choose `all` for every Event, `upcoming` for Events that end today or later (including Events in progress), or `past` for Events that ended before today. A year selects Events that start in that calendar year. Today is based on your workspace's time zone. When you use this filter, the four date filters are ignored. */
    public EventsListLitesRequest filterByEventStartDateCategory(String value) { put("filter_by_event_start_date_category", value); return this; }

    /** The ID of the custom text or dropdown field to filter. */
    public EventsListLitesRequest filterByCustomFieldValueSettingId(Long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    public EventsListLitesRequest filterByCustomFieldValueSettingId(long value) { put("filter_by_custom_field_value_setting_id", value); return this; }

    /** The value to match in the selected custom field. */
    public EventsListLitesRequest filterByCustomFieldValueSettingValue(String value) { put("filter_by_custom_field_value_setting_value", value); return this; }

    /** How the custom-field value is compared: `exact` matches the whole saved value and `contains` matches part of it. Leave it out to use `exact`. Works with either custom-field filter form. */
    public EventsListLitesRequest filterByCustomFieldValueSettingMatch(String value) { put("filter_by_custom_field_value_setting_match", value); return this; }

    /** How to sort the Events. Omit, or use an unrecognized value, to keep the default Event start date order, earliest first. */
    public EventsListLitesRequest resultSort(String value) { put("$result_sort", value); return this; }

    /** Only include Events added or updated at or after this date and time. */
    public EventsListLitesRequest filterByLastUpdateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_last_update_timestamp_greater_than_or_equal_to", value); return this; }

    /** The maximum number of Events to return. Omit to return all remaining matches. */
    public EventsListLitesRequest limit(Long value) { put("$limit", value); return this; }

    public EventsListLitesRequest limit(long value) { put("$limit", value); return this; }

    /** How many matching Events to skip. To get the next page, add the number of Events you received to the current offset. */
    public EventsListLitesRequest offset(Long value) { put("$offset", value); return this; }

    public EventsListLitesRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsListLitesRequest clear(String name) { put(name, null); return this; }
}
