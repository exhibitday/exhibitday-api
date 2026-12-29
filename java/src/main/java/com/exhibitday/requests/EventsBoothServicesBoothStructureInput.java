// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The service's booth structure details. */
public final class EventsBoothServicesBoothStructureInput extends RequestValues {
    /** Exhibit / Structure Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesBoothStructureInput exhibitStructureTypeId(Long value) { put("exhibit_structure_type_id", value); return this; }

    public EventsBoothServicesBoothStructureInput exhibitStructureTypeId(long value) { put("exhibit_structure_type_id", value); return this; }

    /** Exhibit Footprint / Dimensions. Optional text; up to 400 characters. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput boothSizeFootprint(String value) { put("booth_size_footprint", value); return this; }

    /** Structural Components Supplied. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
    public EventsBoothServicesBoothStructureInput structureComponents(String value) { put("structure_components", value); return this; }

    /** Layout Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
    public EventsBoothServicesBoothStructureInput configurationLayoutRequirements(String value) { put("configuration_layout_requirements", value); return this; }

    /** Height / Structural Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
    public EventsBoothServicesBoothStructureInput heightStructuralRequirements(String value) { put("height_structural_requirements", value); return this; }

    /** Graphics Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput graphicsIncluded(Boolean value) { put("graphics_included", value); return this; }

    /** Flooring Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput flooringIncluded(Boolean value) { put("flooring_included", value); return this; }

    /** Furniture Included. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput furnitureIncluded(Boolean value) { put("furniture_included", value); return this; }

    /** Included Items / Services. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
    public EventsBoothServicesBoothStructureInput includedComponentsServices(String value) { put("included_components_services", value); return this; }

    /** Drawing / Rendering Required. Use true, false or JSON null for Not Specified. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesBoothStructureInput drawingRenderingRequired(Boolean value) { put("drawing_rendering_required", value); return this; }

    /** Drawing / Rendering Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput drawingRenderingDueDate(String value) { put("drawing_rendering_due_date", value); return this; }

    /** Drawing / Rendering Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 24. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesBoothStructureInput drawingRenderingDueDate(LocalDate value) { put("drawing_rendering_due_date", value); return this; }

    /** Drawing / Rendering Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesBoothStructureInput drawingRenderingApprovalStatusId(Long value) { put("drawing_rendering_approval_status_id", value); return this; }

    public EventsBoothServicesBoothStructureInput drawingRenderingApprovalStatusId(long value) { put("drawing_rendering_approval_status_id", value); return this; }

    /** Additional Structure Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 24. */
    public EventsBoothServicesBoothStructureInput otherStructureRequirements(String value) { put("other_structure_requirements", value); return this; }

    /** Installation / Dismantle Coverage. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesBoothStructureInput installationDismantleCoverageId(Long value) { put("installation_dismantle_coverage_id", value); return this; }

    public EventsBoothServicesBoothStructureInput installationDismantleCoverageId(long value) { put("installation_dismantle_coverage_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesBoothStructureInput clear(String name) { put(name, null); return this; }
}
