// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceBoothStructureFields record. */
public final class BoothServiceBoothStructureFields {
    @JsonProperty("exhibit_structure_type_id") private Long exhibitStructureTypeId;
    @JsonProperty("booth_size_footprint") private String boothSizeFootprint;
    @JsonProperty("structure_components") private String structureComponents;
    @JsonProperty("configuration_layout_requirements") private String configurationLayoutRequirements;
    @JsonProperty("height_structural_requirements") private String heightStructuralRequirements;
    @JsonProperty("graphics_included") private Boolean graphicsIncluded;
    @JsonProperty("flooring_included") private Boolean flooringIncluded;
    @JsonProperty("furniture_included") private Boolean furnitureIncluded;
    @JsonProperty("included_components_services") private String includedComponentsServices;
    @JsonProperty("drawing_rendering_required") private Boolean drawingRenderingRequired;
    @JsonProperty("drawing_rendering_due_date") private String drawingRenderingDueDate;
    @JsonProperty("drawing_rendering_approval_status_id") private Long drawingRenderingApprovalStatusId;
    @JsonProperty("other_structure_requirements") private String otherStructureRequirements;
    @JsonProperty("installation_dismantle_coverage_id") private Long installationDismantleCoverageId;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getExhibitStructureTypeId() { return exhibitStructureTypeId; }

    /** Can be null. */
    public String getBoothSizeFootprint() { return boothSizeFootprint; }

    /** Can be null. */
    public String getStructureComponents() { return structureComponents; }

    /** Can be null. */
    public String getConfigurationLayoutRequirements() { return configurationLayoutRequirements; }

    /** Can be null. */
    public String getHeightStructuralRequirements() { return heightStructuralRequirements; }

    /** Can be null. */
    public Boolean getGraphicsIncluded() { return graphicsIncluded; }

    /** Can be null. */
    public Boolean getFlooringIncluded() { return flooringIncluded; }

    /** Can be null. */
    public Boolean getFurnitureIncluded() { return furnitureIncluded; }

    /** Can be null. */
    public String getIncludedComponentsServices() { return includedComponentsServices; }

    /** Can be null. */
    public Boolean getDrawingRenderingRequired() { return drawingRenderingRequired; }

    /** Can be null. */
    public String getDrawingRenderingDueDate() { return drawingRenderingDueDate; }

    /** Can be null. */
    public Long getDrawingRenderingApprovalStatusId() { return drawingRenderingApprovalStatusId; }

    /** Can be null. */
    public String getOtherStructureRequirements() { return otherStructureRequirements; }

    /** Can be null. */
    public Long getInstallationDismantleCoverageId() { return installationDismantleCoverageId; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
