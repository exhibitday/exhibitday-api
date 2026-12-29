// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The service's signage details. */
public final class EventsBoothServicesSignageInput extends RequestValues {
    /** Graphic / Printed Item Type. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput signGraphicType(String value) { put("sign_graphic_type", value); return this; }

    /** Quantity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesSignageInput quantity(String value) { put("quantity", value); return this; }

    /** Finished Dimensions. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput dimensions(String value) { put("dimensions", value); return this; }

    /** Material / Finish. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput materialFinish(String value) { put("material_finish", value); return this; }

    /** Display / Placement Location. Optional text; up to 400 characters. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput placementLocation(String value) { put("placement_location", value); return this; }

    /** Delivery / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3. */
    public EventsBoothServicesSignageInput mountingInstallationRequirements(String value) { put("mounting_installation_requirements", value); return this; }

    /** Artwork File Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 3. */
    public EventsBoothServicesSignageInput artworkSpecifications(String value) { put("artwork_specifications", value); return this; }

    /** Artwork Submission Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput artworkDueDate(String value) { put("artwork_due_date", value); return this; }

    /** Artwork Submission Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesSignageInput artworkDueDate(LocalDate value) { put("artwork_due_date", value); return this; }

    /** Artwork Approval Status. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesSignageInput artworkStatusId(Long value) { put("artwork_status_id", value); return this; }

    public EventsBoothServicesSignageInput artworkStatusId(long value) { put("artwork_status_id", value); return this; }

    /** Delivery / Installation Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesSignageInput deliveryInstallationDueDate(String value) { put("delivery_installation_due_date", value); return this; }

    /** Delivery / Installation Due Date. Use YYYY-MM-DD without a time or time zone. Applies to service type 3. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesSignageInput deliveryInstallationDueDate(LocalDate value) { put("delivery_installation_due_date", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesSignageInput clear(String name) { put(name, null); return this; }
}
