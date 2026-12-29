// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for workspaceSettings.update. */
public final class WorkspaceSettingsUpdateRequest extends RequestValues {
    /** The workspace name. A changed name must have 1 to 30 characters, excluding surrounding spaces. Some emoji count as more than one character. A blank name keeps the current name and returns a warning; your other changes are still saved. */
    public WorkspaceSettingsUpdateRequest name(String value) { put("name", value); return this; }

    /** The ID of a time zone in available_options.timezones. IDs are matched without regard to case or surrounding spaces and saved with the listed spelling. */
    public WorkspaceSettingsUpdateRequest timezoneId(String value) { put("timezone_id", value); return this; }

    /** The currency used to display workspace amounts. Choose an ID from available_options.currencies. Changing the currency changes the symbol shown on all amounts; the numbers are not converted. */
    public WorkspaceSettingsUpdateRequest workspaceCurrencyId(Long value) { put("workspace_currency_id", value); return this; }

    public WorkspaceSettingsUpdateRequest workspaceCurrencyId(long value) { put("workspace_currency_id", value); return this; }

    /** Choose First Last to show the given name before the family name, or Last, First to show the family name first. */
    public WorkspaceSettingsUpdateRequest userDisplayNameFormatId(Long value) { put("user_display_name_format_id", value); return this; }

    public WorkspaceSettingsUpdateRequest userDisplayNameFormatId(long value) { put("user_display_name_format_id", value); return this; }

    /** Smart considers each Event's Participation Status before warning about overlapping attendee bookings. Strict warns for all such overlaps. Disabled turns these warnings off. */
    public WorkspaceSettingsUpdateRequest attendeeDoubleBookWarningModeId(Long value) { put("attendee_double_book_warning_mode_id", value); return this; }

    public WorkspaceSettingsUpdateRequest attendeeDoubleBookWarningModeId(long value) { put("attendee_double_book_warning_mode_id", value); return this; }

    /** Whether the Recent Activity Feed is enabled. */
    public WorkspaceSettingsUpdateRequest isActivityFeedEnabled(Boolean value) { put("is_activity_feed_enabled", value); return this; }

    /** Whether Event IDs are displayed. */
    public WorkspaceSettingsUpdateRequest isEventIdDisplayEnabled(Boolean value) { put("is_event_id_display_enabled", value); return this; }

    /** Choose Compact for smaller Event cards or Expanded for larger cards. */
    public WorkspaceSettingsUpdateRequest eventCardsViewModeId(Long value) { put("event_cards_view_mode_id", value); return this; }

    public WorkspaceSettingsUpdateRequest eventCardsViewModeId(long value) { put("event_cards_view_mode_id", value); return this; }

    /** For Team Members and Guests, show an Access Denied message when an area is unavailable, or hide the unavailable area. */
    public WorkspaceSettingsUpdateRequest userPermissionDenialBehaviorTypeId(Long value) { put("user_permission_denial_behavior_type_id", value); return this; }

    public WorkspaceSettingsUpdateRequest userPermissionDenialBehaviorTypeId(long value) { put("user_permission_denial_behavior_type_id", value); return this; }

    /** Hide Summary Details keeps linked-item summaries hidden from users who cannot view the item. Show Limited Summaries lets them see a brief summary without granting access to the full item. */
    public WorkspaceSettingsUpdateRequest relatedItemsSummaryModeId(Long value) { put("related_items_summary_mode_id", value); return this; }

    public WorkspaceSettingsUpdateRequest relatedItemsSummaryModeId(long value) { put("related_items_summary_mode_id", value); return this; }

    /** Choose Pounds or Kilograms for weight. Changing this preference does not rescale stored measurements. */
    public WorkspaceSettingsUpdateRequest assetWeightUnitTypeId(Long value) { put("asset_weight_unit_type_id", value); return this; }

    public WorkspaceSettingsUpdateRequest assetWeightUnitTypeId(long value) { put("asset_weight_unit_type_id", value); return this; }

    /** Choose Inches / Cubic Feet or Centimeters / Cubic Meters for dimensions and volume. Changing this preference does not rescale stored measurements. */
    public WorkspaceSettingsUpdateRequest assetDimensionsUnitTypeId(Long value) { put("asset_dimensions_unit_type_id", value); return this; }

    public WorkspaceSettingsUpdateRequest assetDimensionsUnitTypeId(long value) { put("asset_dimensions_unit_type_id", value); return this; }

    /** The month in which the budget year starts. Changing it changes which budget year each cost belongs to. This affects Annual Budget and Metrics reports and API results grouped or filtered by budget year. */
    public WorkspaceSettingsUpdateRequest workspaceFiscalYearStartMonth(BigDecimal value) { put("workspace_fiscal_year_start_month", value); return this; }

    /** This setting is for Planna (ExhibitDay's AI Assistant / Chatbot). Data-restricted answers questions about ExhibitDay features. Data-enabled can use workspace data. Disabled turns the AI Assistant off. Send a different value only when GET returns a number for this field. */
    public WorkspaceSettingsUpdateRequest aiChatbotAvailabilityTypeId(Long value) { put("ai_chatbot_availability_type_id", value); return this; }

    public WorkspaceSettingsUpdateRequest aiChatbotAvailabilityTypeId(long value) { put("ai_chatbot_availability_type_id", value); return this; }

    /** MCP Access controls how users can work with ChatGPT, Claude, and other AI assistants in ExhibitDay. With Read-only (Allow viewing only), users can ask their AI assistants to find information and answer questions about workspace data. */
    public WorkspaceSettingsUpdateRequest mcpServerAvailabilityTypeId(Long value) { put("mcp_server_availability_type_id", value); return this; }

    public WorkspaceSettingsUpdateRequest mcpServerAvailabilityTypeId(long value) { put("mcp_server_availability_type_id", value); return this; }

    /** The "Allow deleting records" checkbox under MCP Access. true lets users ask their AI assistants to delete things, such as Events, Tasks, Assets, records, comments, attachments, Task sections and Storage Locations. false keeps adding and changing records but blocks deleting through AI assistants */
    public WorkspaceSettingsUpdateRequest isMcpDeletionAllowed(Boolean value) { put("is_mcp_deletion_allowed", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public WorkspaceSettingsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public WorkspaceSettingsUpdateRequest clear(String name) { put(name, null); return this; }
}
