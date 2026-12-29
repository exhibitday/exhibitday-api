// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for references.usersAndResources. */
public final class ReferencesUsersAndResourcesRequest extends RequestValues {
    /** Pass in true to only include the users who can have tasks assigned to them (resources, and users who can't be assigned tasks, are left out). */
    public ReferencesUsersAndResourcesRequest filterByCanHaveTasksAssigned(Boolean value) { put("filter_by_can_have_tasks_assigned", value); return this; }

    /** Only include users and Resources whose name contains every word you send, in any order. Each word is looked for in the first and last name, so Jane Smith, Smith Jane and Smith, Jane find the same person. Letter case, accents and surrounding spaces are ignored; email addresses are not searched. */
    public ReferencesUsersAndResourcesRequest filterByNameContainsText(String value) { put("filter_by_name_contains_text", value); return this; }
}
