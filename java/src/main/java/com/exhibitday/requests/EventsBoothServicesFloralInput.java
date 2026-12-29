// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's floral details. */
public final class EventsBoothServicesFloralInput extends RequestValues {
    /** Arrangement / Decor Type. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFloralInput arrangementDecorType(String value) { put("arrangement_decor_type", value); return this; }

    /** Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesFloralInput quantity(String value) { put("quantity", value); return this; }

    /** Color / Theme. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFloralInput colorTheme(String value) { put("color_theme", value); return this; }

    /** Placement. Optional text; up to 400 characters. Applies to service type 5. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFloralInput placement(String value) { put("placement", value); return this; }

    /** Container / Planter Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
    public EventsBoothServicesFloralInput containerPlanterRequirements(String value) { put("container_planter_requirements", value); return this; }

    /** Refresh / Maintenance Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
    public EventsBoothServicesFloralInput refreshMaintenanceRequirements(String value) { put("refresh_maintenance_requirements", value); return this; }

    /** Removal / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 5. */
    public EventsBoothServicesFloralInput removalPickupRequirements(String value) { put("removal_pickup_requirements", value); return this; }
}
