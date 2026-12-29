// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's flooring details. */
public final class EventsBoothServicesFlooringInput extends RequestValues {
    /** Flooring Type. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFlooringInput flooringType(String value) { put("flooring_type", value); return this; }

    /** Color / Finish. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFlooringInput colorFinish(String value) { put("color_finish", value); return this; }

    /** Flooring Area / Dimensions. Optional text; up to 400 characters. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFlooringInput areaDimensions(String value) { put("area_dimensions", value); return this; }

    /** Padding Required. Use true, false or JSON null for Not Specified. Applies to service type 4. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFlooringInput paddingRequired(Boolean value) { put("padding_required", value); return this; }

    /** Edge / Transition Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
    public EventsBoothServicesFlooringInput edgeTransitionRequirements(String value) { put("edge_transition_requirements", value); return this; }

    /** Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
    public EventsBoothServicesFlooringInput installationRequirements(String value) { put("installation_requirements", value); return this; }

    /** Removal Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 4. */
    public EventsBoothServicesFlooringInput removalRequirements(String value) { put("removal_requirements", value); return this; }
}
