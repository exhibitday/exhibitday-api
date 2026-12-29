// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** The service's lead retrieval details. */
public final class EventsBoothServicesLeadRetrievalInput extends RequestValues {
    /** Platform / System. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput providerPlatform(String value) { put("provider_platform", value); return this; }

    /** Device / License Type. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput deviceLicenseType(String value) { put("device_license_type", value); return this; }

    /** Number of Devices / Licenses. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesLeadRetrievalInput numberOfDevicesLicenses(String value) { put("number_of_devices_licenses", value); return this; }

    /** Device Delivery / Pickup Method. Optional text; up to 400 characters. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput pickupDeliveryMethod(String value) { put("pickup_delivery_method", value); return this; }

    /** Training Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
    public EventsBoothServicesLeadRetrievalInput trainingRequirements(String value) { put("training_requirements", value); return this; }

    /** Data Export / Integration Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
    public EventsBoothServicesLeadRetrievalInput dataExportIntegrationRequirements(String value) { put("data_export_integration_requirements", value); return this; }

    /** Device Return Required. Use true, false or JSON null for Not Specified. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput returnRequired(Boolean value) { put("return_required", value); return this; }

    /** Device Return Deadline. Use YYYY-MM-DD without a time or time zone. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput returnDeadline(String value) { put("return_deadline", value); return this; }

    /** Device Return Deadline. Use YYYY-MM-DD without a time or time zone. Applies to service type 7. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesLeadRetrievalInput returnDeadline(LocalDate value) { put("return_deadline", value); return this; }

    /** Device Return / Drop-off Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
    public EventsBoothServicesLeadRetrievalInput returnDropOffInstructions(String value) { put("return_drop_off_instructions", value); return this; }

    /** App / Access Instructions. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 7. */
    public EventsBoothServicesLeadRetrievalInput appAccessInstructions(String value) { put("app_access_instructions", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesLeadRetrievalInput clear(String name) { put(name, null); return this; }
}
