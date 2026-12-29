// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for events.miscExpensesCredits.list. */
public final class EventsMiscExpensesCreditsListRequest extends RequestValues {
    /** Only include miscellaneous expenses/credits for a given event. */
    public EventsMiscExpensesCreditsListRequest filterByEventId(Long value) { put("filter_by_event_id", value); return this; }

    public EventsMiscExpensesCreditsListRequest filterByEventId(long value) { put("filter_by_event_id", value); return this; }

    /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_1 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_1 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public EventsMiscExpensesCreditsListRequest filterByIntegrationMetadataField1(String value) { put("filter_by_integration_metadata_field_1", value); return this; }

    /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_2 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_2 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public EventsMiscExpensesCreditsListRequest filterByIntegrationMetadataField2(String value) { put("filter_by_integration_metadata_field_2", value); return this; }

    /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_3 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_3 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public EventsMiscExpensesCreditsListRequest filterByIntegrationMetadataField3(String value) { put("filter_by_integration_metadata_field_3", value); return this; }

    /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_4 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_4 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public EventsMiscExpensesCreditsListRequest filterByIntegrationMetadataField4(String value) { put("filter_by_integration_metadata_field_4", value); return this; }

    /** Only include event miscellaneous expenses/credits that have their integration_metadata_field_5 property equal to the value you pass in for this parameter. Note: The integration_metadata_field_5 property is an integration-specific text field only accessible via the ExhibitDay API. */
    public EventsMiscExpensesCreditsListRequest filterByIntegrationMetadataField5(String value) { put("filter_by_integration_metadata_field_5", value); return this; }

    /** Only include miscellaneous expenses/credits that were added or changed on or after this date and time, for example 2026-10-14T18:30:00 (a date alone, such as 2026-10-14, means midnight). Responses give event_misc_expense_credit_last_update_timestamp in UTC (it ends in Z), and that value can be passed back unchanged */
    public EventsMiscExpensesCreditsListRequest filterByLastUpdateTimestampGreaterThanOrEqualTo(String value) { put("filter_by_last_update_timestamp_greater_than_or_equal_to", value); return this; }

    /** The most miscellaneous expenses/credits to return (a whole number of 1 or more). Use it with $offset to read a long list in pages: total_records in the response counts every matching miscellaneous expense/credit and has_more is true while more pages follow (the X-Total-Count header carries the total too). */
    public EventsMiscExpensesCreditsListRequest limit(Long value) { put("$limit", value); return this; }

    public EventsMiscExpensesCreditsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many miscellaneous expenses/credits to skip before the first one returned (a whole number; 0 by default). For the next page, add the number of miscellaneous expenses/credits you received to $offset. */
    public EventsMiscExpensesCreditsListRequest offset(Long value) { put("$offset", value); return this; }

    public EventsMiscExpensesCreditsListRequest offset(long value) { put("$offset", value); return this; }

    /** Return records tagged with these users or resources. Send one user ID or an array of user IDs, for example "user-id" or ["user-id","other-user-id"]. Omit, leave blank or send [] for no tagged-user filter. Duplicate IDs collapse. */
    public EventsMiscExpensesCreditsListRequest filterByTaggedUserIds(List<String> value) { put("filter_by_tagged_user_ids", value); return this; }

    /** How to match the selected tagged people. Omit or leave blank to return records tagged with at least one selected person (the default), or require every selected person; records can have other tags too. This combines with the other filters before counting and paging. */
    public EventsMiscExpensesCreditsListRequest filterByTaggedUserIdsMatchType(String value) { put("filter_by_tagged_user_ids_match_type", value); return this; }

    /** Set to true to include each record's related_items: the Tasks and items linked to it, with the key to use when adding or removing a link. Omit it or send false to leave related_items out of list results. Single-record GETs always include related_items. */
    public EventsMiscExpensesCreditsListRequest hydrateRelatedItems(Boolean value) { put("hydrate_related_items", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsMiscExpensesCreditsListRequest clear(String name) { put(name, null); return this; }
}
