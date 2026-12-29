// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's furniture details. */
public final class EventsBoothServicesFurnitureInput extends RequestValues {
    /** Furniture / Items Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
    public EventsBoothServicesFurnitureInput furnitureItemsRequired(String value) { put("furniture_items_required", value); return this; }

    /** Size / Dimensions. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFurnitureInput dimensionsSize(String value) { put("dimensions_size", value); return this; }

    /** Color / Finish. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFurnitureInput colorFinish(String value) { put("color_finish", value); return this; }

    /** Placement Location. Optional text; up to 400 characters. Applies to service type 6. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesFurnitureInput placementArea(String value) { put("placement_area", value); return this; }

    /** Assembly / Placement Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
    public EventsBoothServicesFurnitureInput assemblyPlacementRequirements(String value) { put("assembly_placement_requirements", value); return this; }

    /** Return / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 6. */
    public EventsBoothServicesFurnitureInput returnPickupRequirements(String value) { put("return_pickup_requirements", value); return this; }
}
