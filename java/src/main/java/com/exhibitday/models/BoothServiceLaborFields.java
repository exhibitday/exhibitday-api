// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.exhibitday.Transport;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** BoothServiceLaborFields record. */
public final class BoothServiceLaborFields {
    @JsonProperty("scope_of_work") private String scopeOfWork;
    @JsonProperty("crew_size") private String crewSize;
    @JsonProperty("estimated_labor_hours") private String estimatedLaborHours;
    @JsonProperty("work_area") private String workArea;
    @JsonProperty("skill_classification_requirements") private String skillClassificationRequirements;
    @JsonProperty("tools_equipment_requirements") private String toolsEquipmentRequirements;
    @JsonProperty("special_instructions") private String specialInstructions;
    @JsonProperty("work_phase_id") private Long workPhaseId;
    @JsonProperty("booth_components_materials") private String boothComponentsMaterials;
    @JsonProperty("specialty_discipline") private String specialtyDiscipline;
    @JsonProperty("required_credentials") private String requiredCredentials;
    @JsonProperty("forklift_type_capacity") private String forkliftTypeCapacity;
    @JsonProperty("operator_included") private Boolean operatorIncluded;
    @JsonProperty("lift_material_description") private String liftMaterialDescription;
    @JsonProperty("pickup_placement_requirements") private String pickupPlacementRequirements;
    @JsonProperty("service_frequency") private String serviceFrequency;
    @JsonProperty("transportation_type") private String transportationType;
    @JsonProperty("people_materials_transported") private String peopleMaterialsTransported;
    @JsonProperty("vehicle_capacity_requirements") private String vehicleCapacityRequirements;
    @JsonProperty("pickup_drop_off_requirements") private String pickupDropOffRequirements;
    @JsonProperty("security_service_type") private String securityServiceType;
    @JsonProperty("access_coverage_requirements") private String accessCoverageRequirements;
    @JsonProperty("role_function") private String roleFunction;
    @JsonProperty("skills_qualifications") private String skillsQualifications;
    @JsonProperty("language_requirements") private String languageRequirements;
    @JsonProperty("dress_uniform_requirements") private String dressUniformRequirements;
    @JsonProperty("training_briefing_requirements") private String trainingBriefingRequirements;
    @JsonProperty("rigging_scope") private String riggingScope;
    @JsonProperty("suspended_item_structure") private String suspendedItemStructure;
    @JsonProperty("number_of_rigging_points") private String numberOfRiggingPoints;
    @JsonProperty("height") private String height;
    @JsonProperty("motor_hoist_requirements") private String motorHoistRequirements;
    @JsonProperty("engineering_drawing_required") private Boolean engineeringDrawingRequired;
    @JsonProperty("drawing_due_date") private String drawingDueDate;
    @JsonProperty("approval_status_id") private Long approvalStatusId;
    @JsonProperty("cleaning_services_required") private List<Long> cleaningServicesRequired;
    @JsonProperty("forklift_service_hours") private String forkliftServiceHours;
    @JsonProperty("heaviest_load_weight") private String heaviestLoadWeight;
    @JsonProperty("total_suspended_weight") private String totalSuspendedWeight;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getScopeOfWork() { return scopeOfWork; }

    /** Can be null. */
    public String getCrewSize() { return crewSize; }

    /** Can be null. */
    public String getEstimatedLaborHours() { return estimatedLaborHours; }

    /** Can be null. */
    public String getWorkArea() { return workArea; }

    /** Can be null. */
    public String getSkillClassificationRequirements() { return skillClassificationRequirements; }

    /** Can be null. */
    public String getToolsEquipmentRequirements() { return toolsEquipmentRequirements; }

    /** Can be null. */
    public String getSpecialInstructions() { return specialInstructions; }

    /** Can be null. */
    public Long getWorkPhaseId() { return workPhaseId; }

    /** Can be null. */
    public String getBoothComponentsMaterials() { return boothComponentsMaterials; }

    /** Can be null. */
    public String getSpecialtyDiscipline() { return specialtyDiscipline; }

    /** Can be null. */
    public String getRequiredCredentials() { return requiredCredentials; }

    /** Can be null. */
    public String getForkliftTypeCapacity() { return forkliftTypeCapacity; }

    /** Can be null. */
    public Boolean getOperatorIncluded() { return operatorIncluded; }

    /** Can be null. */
    public String getLiftMaterialDescription() { return liftMaterialDescription; }

    /** Can be null. */
    public String getPickupPlacementRequirements() { return pickupPlacementRequirements; }

    /** Can be null. */
    public String getServiceFrequency() { return serviceFrequency; }

    /** Can be null. */
    public String getTransportationType() { return transportationType; }

    /** Can be null. */
    public String getPeopleMaterialsTransported() { return peopleMaterialsTransported; }

    /** Can be null. */
    public String getVehicleCapacityRequirements() { return vehicleCapacityRequirements; }

    /** Can be null. */
    public String getPickupDropOffRequirements() { return pickupDropOffRequirements; }

    /** Can be null. */
    public String getSecurityServiceType() { return securityServiceType; }

    /** Can be null. */
    public String getAccessCoverageRequirements() { return accessCoverageRequirements; }

    /** Can be null. */
    public String getRoleFunction() { return roleFunction; }

    /** Can be null. */
    public String getSkillsQualifications() { return skillsQualifications; }

    /** Can be null. */
    public String getLanguageRequirements() { return languageRequirements; }

    /** Can be null. */
    public String getDressUniformRequirements() { return dressUniformRequirements; }

    /** Can be null. */
    public String getTrainingBriefingRequirements() { return trainingBriefingRequirements; }

    /** Can be null. */
    public String getRiggingScope() { return riggingScope; }

    /** Can be null. */
    public String getSuspendedItemStructure() { return suspendedItemStructure; }

    /** Can be null. */
    public String getNumberOfRiggingPoints() { return numberOfRiggingPoints; }

    /** Can be null. */
    public String getHeight() { return height; }

    /** Can be null. */
    public String getMotorHoistRequirements() { return motorHoistRequirements; }

    /** Can be null. */
    public Boolean getEngineeringDrawingRequired() { return engineeringDrawingRequired; }

    /** Can be null. */
    public String getDrawingDueDate() { return drawingDueDate; }

    /** Can be null. */
    public Long getApprovalStatusId() { return approvalStatusId; }

    /** Can be null. */
    public List<Long> getCleaningServicesRequired() { return cleaningServicesRequired; }

    /** Can be null. */
    public String getForkliftServiceHours() { return forkliftServiceHours; }

    /** Can be null. */
    public String getHeaviestLoadWeight() { return heaviestLoadWeight; }

    /** Can be null. */
    public String getTotalSuspendedWeight() { return totalSuspendedWeight; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
