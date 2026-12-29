// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The Booth Operations fields shown for this activity type. Send an object using the fields listed below. On PATCH, omitted members keep their current values; JSON null clears a member, and an empty text member clears its text. Within the object, the text "null" remains literal text. */
public final class EventsPlaybookActivitiesBoothOperationsInput extends RequestValues {
    /** Area Or Station. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput areaOrStation(String value) { put("area_or_station", value); return this; }

    /** Required Headcount. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput requiredHeadcount(String value) { put("required_headcount", value); return this; }

    /** Team Staffing Requirements. Optional text, up to 150 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput teamStaffingRequirements(String value) { put("team_staffing_requirements", value); return this; }

    /** On Site Contact Name. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput onSiteContactName(String value) { put("on_site_contact_name", value); return this; }

    /** On Site Contact Phone. Optional text, up to 50 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput onSiteContactPhone(String value) { put("on_site_contact_phone", value); return this; }

    /** On Site Contact Email. Optional text, up to 320 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput onSiteContactEmail(String value) { put("on_site_contact_email", value); return this; }

    /** Materials Equipment. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesBoothOperationsInput materialsEquipment(String value) { put("materials_equipment", value); return this; }

    /** Handoff Instructions. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesBoothOperationsInput handoffInstructions(String value) { put("handoff_instructions", value); return this; }

    /** Blocking Issue. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH */
    public EventsPlaybookActivitiesBoothOperationsInput blockingIssue(String value) { put("blocking_issue", value); return this; }

    /** Inspection Result. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesBoothOperationsInput inspectionResultId(Long value) { put("inspection_result_id", value); return this; }

    public EventsPlaybookActivitiesBoothOperationsInput inspectionResultId(long value) { put("inspection_result_id", value); return this; }

    /** Inspection Scope Type. Optional text, up to 200 characters, excluding surrounding spaces. The activity type, role and other choices decide whether this field applies. Omit it to keep its value on PATCH; JSON null clears it. */
    public EventsPlaybookActivitiesBoothOperationsInput inspectionScopeType(String value) { put("inspection_scope_type", value); return this; }

    /** Issues Deficiencies. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesBoothOperationsInput issuesDeficiencies(String value) { put("issues_deficiencies", value); return this; }

    /** Corrective Action Followup. Optional plain text with line breaks. Saved text and the editor count must each fit 30,000 characters, including formatting. Older over-limit text may be kept or shortened, but cannot grow. The activity type, role and other choices decide whether this field applies. */
    public EventsPlaybookActivitiesBoothOperationsInput correctiveActionFollowUp(String value) { put("corrective_action_follow_up", value); return this; }

    /** Execution Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesBoothOperationsInput executionStatusId(Long value) { put("execution_status_id", value); return this; }

    public EventsPlaybookActivitiesBoothOperationsInput executionStatusId(long value) { put("execution_status_id", value); return this; }

    /** Staffing Status. Send a JSON integer, or JSON null for no choice. The activity type, your role and related choices determine whether it applies; a choice that no longer applies can be cleared or reset. */
    public EventsPlaybookActivitiesBoothOperationsInput staffingStatusId(Long value) { put("staffing_status_id", value); return this; }

    public EventsPlaybookActivitiesBoothOperationsInput staffingStatusId(long value) { put("staffing_status_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsPlaybookActivitiesBoothOperationsInput clear(String name) { put(name, null); return this; }
}
