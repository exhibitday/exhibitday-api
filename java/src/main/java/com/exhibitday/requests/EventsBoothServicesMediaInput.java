// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** The service's media details. */
public final class EventsBoothServicesMediaInput extends RequestValues {
    /** Coverage Type. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesMediaInput coverageTypeId(Long value) { put("coverage_type_id", value); return this; }

    public EventsBoothServicesMediaInput coverageTypeId(long value) { put("coverage_type_id", value); return this; }

    /** Coverage Scope / Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput coverageScopeRequirements(String value) { put("coverage_scope_requirements", value); return this; }

    /** Subjects / Shot List / Key Moments. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput shotListKeyMoments(String value) { put("shot_list_key_moments", value); return this; }

    /** Estimated Coverage Hours. Use a nonnegative number up to 9,999,999.99 with at most two decimal places. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMediaInput estimatedCoverageHours(BigDecimal value) { put("estimated_coverage_hours", value); return this; }

    /** Deliverables. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput deliverables(String value) { put("deliverables", value); return this; }

    /** Editing / Post-Production Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput editingPostProductionRequirements(String value) { put("editing_post_production_requirements", value); return this; }

    /** Delivery Format / Resolution. Optional text; up to 400 characters. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMediaInput deliveryFormatResolution(String value) { put("delivery_format_resolution", value); return this; }

    /** Media Delivery Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMediaInput deliveryDueDate(String value) { put("delivery_due_date", value); return this; }

    /** Media Delivery Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 25. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMediaInput deliveryDueDate(LocalDate value) { put("delivery_due_date", value); return this; }

    /** Usage / Licensing Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput usageLicensingRequirements(String value) { put("usage_licensing_requirements", value); return this; }

    /** Special Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 25. */
    public EventsBoothServicesMediaInput specialInstructions(String value) { put("special_instructions", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesMediaInput clear(String name) { put(name, null); return this; }
}
