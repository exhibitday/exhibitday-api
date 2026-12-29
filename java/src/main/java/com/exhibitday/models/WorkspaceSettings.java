// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** WorkspaceSettings record. */
public final class WorkspaceSettings {
    @JsonProperty("name") private String name;
    @JsonProperty("timezone_id") private String timezoneId;
    @JsonProperty("workspace_currency_id") private Integer workspaceCurrencyId;
    @JsonProperty("workspace_currency_code") private String workspaceCurrencyCode;
    @JsonProperty("workspace_currency_symbol") private String workspaceCurrencySymbol;
    @JsonProperty("user_display_name_format_id") private Integer userDisplayNameFormatId;
    @JsonProperty("attendee_double_book_warning_mode_id") private Integer attendeeDoubleBookWarningModeId;
    @JsonProperty("is_activity_feed_enabled") private Boolean isActivityFeedEnabled;
    @JsonProperty("is_event_id_display_enabled") private Boolean isEventIdDisplayEnabled;
    @JsonProperty("event_cards_view_mode_id") private Integer eventCardsViewModeId;
    @JsonProperty("user_permission_denial_behavior_type_id") private Integer userPermissionDenialBehaviorTypeId;
    @JsonProperty("related_items_summary_mode_id") private Integer relatedItemsSummaryModeId;
    @JsonProperty("asset_weight_unit_type_id") private Integer assetWeightUnitTypeId;
    @JsonProperty("asset_dimensions_unit_type_id") private Integer assetDimensionsUnitTypeId;
    @JsonProperty("workspace_fiscal_year_start_month") private Integer workspaceFiscalYearStartMonth;
    @JsonProperty("ai_chatbot_availability_type_id") private Integer aiChatbotAvailabilityTypeId;
    @JsonProperty("mcp_server_availability_type_id") private Integer mcpServerAvailabilityTypeId;
    @JsonProperty("is_mcp_deletion_allowed") private Boolean isMcpDeletionAllowed;
    @JsonProperty("available_options") private WorkspaceSettingsAvailableOptions availableOptions;
    @JsonProperty("exhibitday_url") private String exhibitdayUrl;
    @JsonProperty("record_revision") private String recordRevision;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getTimezoneId() { return timezoneId; }

    public Integer getWorkspaceCurrencyId() { return workspaceCurrencyId; }

    /** Can be null. */
    public String getWorkspaceCurrencyCode() { return workspaceCurrencyCode; }

    /** Can be null. */
    public String getWorkspaceCurrencySymbol() { return workspaceCurrencySymbol; }

    public Integer getUserDisplayNameFormatId() { return userDisplayNameFormatId; }

    public Integer getAttendeeDoubleBookWarningModeId() { return attendeeDoubleBookWarningModeId; }

    public Boolean getIsActivityFeedEnabled() { return isActivityFeedEnabled; }

    public Boolean getIsEventIdDisplayEnabled() { return isEventIdDisplayEnabled; }

    public Integer getEventCardsViewModeId() { return eventCardsViewModeId; }

    public Integer getUserPermissionDenialBehaviorTypeId() { return userPermissionDenialBehaviorTypeId; }

    public Integer getRelatedItemsSummaryModeId() { return relatedItemsSummaryModeId; }

    public Integer getAssetWeightUnitTypeId() { return assetWeightUnitTypeId; }

    public Integer getAssetDimensionsUnitTypeId() { return assetDimensionsUnitTypeId; }

    public Integer getWorkspaceFiscalYearStartMonth() { return workspaceFiscalYearStartMonth; }

    /** Can be null. */
    public Integer getAiChatbotAvailabilityTypeId() { return aiChatbotAvailabilityTypeId; }

    /** Can be null. */
    public Integer getMcpServerAvailabilityTypeId() { return mcpServerAvailabilityTypeId; }

    /** Can be null. */
    public Boolean getIsMcpDeletionAllowed() { return isMcpDeletionAllowed; }

    /** Can be null. */
    public WorkspaceSettingsAvailableOptions getAvailableOptions() { return availableOptions; }

    /** The record's page in ExhibitDay. Can be null. */
    public String getExhibitdayUrl() { return exhibitdayUrl; }

    /** Identifies this version of the record. Included when you ask for it. Can be null. */
    public String getRecordRevision() { return recordRevision; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
