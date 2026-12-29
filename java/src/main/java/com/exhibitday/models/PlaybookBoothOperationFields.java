// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookBoothOperationFields record. */
public final class PlaybookBoothOperationFields {
    @JsonProperty("area_or_station") private String areaOrStation;
    @JsonProperty("required_headcount") private String requiredHeadcount;
    @JsonProperty("team_staffing_requirements") private String teamStaffingRequirements;
    @JsonProperty("on_site_contact_name") private String onSiteContactName;
    @JsonProperty("on_site_contact_phone") private String onSiteContactPhone;
    @JsonProperty("on_site_contact_email") private String onSiteContactEmail;
    @JsonProperty("materials_equipment") private String materialsEquipment;
    @JsonProperty("handoff_instructions") private String handoffInstructions;
    @JsonProperty("blocking_issue") private String blockingIssue;
    @JsonProperty("inspection_result_id") private Long inspectionResultId;
    @JsonProperty("inspection_scope_type") private String inspectionScopeType;
    @JsonProperty("issues_deficiencies") private String issuesDeficiencies;
    @JsonProperty("corrective_action_follow_up") private String correctiveActionFollowUp;
    @JsonProperty("execution_status_id") private Long executionStatusId;
    @JsonProperty("staffing_status_id") private Long staffingStatusId;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getAreaOrStation() { return areaOrStation; }

    /** Can be null. */
    public String getRequiredHeadcount() { return requiredHeadcount; }

    /** Can be null. */
    public String getTeamStaffingRequirements() { return teamStaffingRequirements; }

    /** Can be null. */
    public String getOnSiteContactName() { return onSiteContactName; }

    /** Can be null. */
    public String getOnSiteContactPhone() { return onSiteContactPhone; }

    /** Can be null. */
    public String getOnSiteContactEmail() { return onSiteContactEmail; }

    /** Can be null. */
    public String getMaterialsEquipment() { return materialsEquipment; }

    /** Can be null. */
    public String getHandoffInstructions() { return handoffInstructions; }

    /** Can be null. */
    public String getBlockingIssue() { return blockingIssue; }

    /** Can be null. */
    public Long getInspectionResultId() { return inspectionResultId; }

    /** Can be null. */
    public String getInspectionScopeType() { return inspectionScopeType; }

    /** Can be null. */
    public String getIssuesDeficiencies() { return issuesDeficiencies; }

    /** Can be null. */
    public String getCorrectiveActionFollowUp() { return correctiveActionFollowUp; }

    /** Can be null. */
    public Long getExecutionStatusId() { return executionStatusId; }

    /** Can be null. */
    public Long getStaffingStatusId() { return staffingStatusId; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
