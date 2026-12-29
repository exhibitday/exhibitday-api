// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import com.exhibitday.Transport;
import java.time.LocalDate;
import java.util.List;

/** The service's labor details. */
public final class EventsBoothServicesLaborInput extends RequestValues {
    /** Scope of Work. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21. */
    public EventsBoothServicesLaborInput scopeOfWork(String value) { put("scope_of_work", value); return this; }

    /** Vendor Crew Size. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput crewSize(String value) { put("crew_size", value); return this; }

    /** Estimated Total Labor Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 11, 12, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput estimatedLaborHours(String value) { put("estimated_labor_hours", value); return this; }

    /** Work Area. Optional text; up to 400 characters. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput workArea(String value) { put("work_area", value); return this; }

    /** Required Trade / Skills. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 13, 15, 16, 19, 23. */
    public EventsBoothServicesLaborInput skillClassificationRequirements(String value) { put("skill_classification_requirements", value); return this; }

    /** Tools / Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 15, 16, 19, 21, 23. */
    public EventsBoothServicesLaborInput toolsEquipmentRequirements(String value) { put("tools_equipment_requirements", value); return this; }

    /** Additional Vendor Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 11, 12, 13, 14, 15, 16, 19, 21, 23. */
    public EventsBoothServicesLaborInput specialInstructions(String value) { put("special_instructions", value); return this; }

    /** Work Phase. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesLaborInput workPhaseId(Long value) { put("work_phase_id", value); return this; }

    public EventsBoothServicesLaborInput workPhaseId(long value) { put("work_phase_id", value); return this; }

    /** Booth Components / Materials Involved. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 11. */
    public EventsBoothServicesLaborInput boothComponentsMaterials(String value) { put("booth_components_materials", value); return this; }

    /** Specialty / Discipline. Optional text; up to 400 characters. Applies to service type 12. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput specialtyDiscipline(String value) { put("specialty_discipline", value); return this; }

    /** Required Credentials / Certifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 12. */
    public EventsBoothServicesLaborInput requiredCredentials(String value) { put("required_credentials", value); return this; }

    /** Forklift Type / Capacity. Optional text; up to 400 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput forkliftTypeCapacity(String value) { put("forklift_type_capacity", value); return this; }

    /** Operator Included. Use true, false or JSON null for Not Specified. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput operatorIncluded(Boolean value) { put("operator_included", value); return this; }

    /** Items / Materials to Be Lifted. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13. */
    public EventsBoothServicesLaborInput liftMaterialDescription(String value) { put("lift_material_description", value); return this; }

    /** Pickup / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 13. */
    public EventsBoothServicesLaborInput pickupPlacementRequirements(String value) { put("pickup_placement_requirements", value); return this; }

    /** Cleaning Frequency. Optional text; up to 400 characters. Applies to service type 14. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput serviceFrequency(String value) { put("service_frequency", value); return this; }

    /** Transport Method. Optional text; up to 400 characters. Applies to service type 15. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput transportationType(String value) { put("transportation_type", value); return this; }

    /** Materials / Equipment Being Transported. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
    public EventsBoothServicesLaborInput peopleMaterialsTransported(String value) { put("people_materials_transported", value); return this; }

    /** Transport Equipment / Capacity Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
    public EventsBoothServicesLaborInput vehicleCapacityRequirements(String value) { put("vehicle_capacity_requirements", value); return this; }

    /** Pickup / Drop-off Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 15. */
    public EventsBoothServicesLaborInput pickupDropOffRequirements(String value) { put("pickup_drop_off_requirements", value); return this; }

    /** Security Service Type. Optional text; up to 400 characters. Applies to service type 16. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput securityServiceType(String value) { put("security_service_type", value); return this; }

    /** Access / Coverage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 16. */
    public EventsBoothServicesLaborInput accessCoverageRequirements(String value) { put("access_coverage_requirements", value); return this; }

    /** Staff Role(s). Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput roleFunction(String value) { put("role_function", value); return this; }

    /** Skills / Qualifications. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
    public EventsBoothServicesLaborInput skillsQualifications(String value) { put("skills_qualifications", value); return this; }

    /** Language Requirements. Optional text; up to 400 characters. Applies to service type 21. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput languageRequirements(String value) { put("language_requirements", value); return this; }

    /** Dress / Uniform Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
    public EventsBoothServicesLaborInput dressUniformRequirements(String value) { put("dress_uniform_requirements", value); return this; }

    /** Training / Briefing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 21. */
    public EventsBoothServicesLaborInput trainingBriefingRequirements(String value) { put("training_briefing_requirements", value); return this; }

    /** Rigging Scope. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
    public EventsBoothServicesLaborInput riggingScope(String value) { put("rigging_scope", value); return this; }

    /** Suspended Item / Structure. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
    public EventsBoothServicesLaborInput suspendedItemStructure(String value) { put("suspended_item_structure", value); return this; }

    /** Number of Rigging Points. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput numberOfRiggingPoints(String value) { put("number_of_rigging_points", value); return this; }

    /** Required Hanging Height. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput height(String value) { put("height", value); return this; }

    /** Motor / Hoist Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 23. */
    public EventsBoothServicesLaborInput motorHoistRequirements(String value) { put("motor_hoist_requirements", value); return this; }

    /** Engineering / Rigging Drawing Required. Use true, false or JSON null for Not Specified. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput engineeringDrawingRequired(Boolean value) { put("engineering_drawing_required", value); return this; }

    /** Drawing Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput drawingDueDate(String value) { put("drawing_due_date", value); return this; }

    /** Drawing Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLaborInput drawingDueDate(LocalDate value) { put("drawing_due_date", value); return this; }

    /** Rigging Drawing Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesLaborInput approvalStatusId(Long value) { put("approval_status_id", value); return this; }

    public EventsBoothServicesLaborInput approvalStatusId(long value) { put("approval_status_id", value); return this; }

    /** Cleaning Services Required. Send an array of JSON integers. JSON null or an empty array leaves the selection empty. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesLaborInput cleaningServicesRequired(List<Long> value) { put("cleaning_services_required", value); return this; }

    /** Estimated Forklift Service Hours. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput forkliftServiceHours(String value) { put("forklift_service_hours", value); return this; }

    /** Heaviest Load Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 13. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput heaviestLoadWeight(String value) { put("heaviest_load_weight", value); return this; }

    /** Estimated Total Suspended Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 23. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLaborInput totalSuspendedWeight(String value) { put("total_suspended_weight", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesLaborInput clear(String name) { put(name, null); return this; }
}
