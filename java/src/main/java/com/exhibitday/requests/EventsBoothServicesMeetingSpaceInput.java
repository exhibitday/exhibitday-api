// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's meeting space details. */
public final class EventsBoothServicesMeetingSpaceInput extends RequestValues {
    /** Room / Space Name. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput roomSpaceName(String value) { put("room_space_name", value); return this; }

    /** Room Capacity. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMeetingSpaceInput capacity(String value) { put("capacity", value); return this; }

    /** Room Setup / Seating Arrangement. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput roomSetupSeatingArrangement(String value) { put("room_setup_seating_arrangement", value); return this; }

    /** Access / Credential Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
    public EventsBoothServicesMeetingSpaceInput accessCredentialRequirements(String value) { put("access_credential_requirements", value); return this; }

    /** Room Signage Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
    public EventsBoothServicesMeetingSpaceInput signageRequirements(String value) { put("signage_requirements", value); return this; }

    /** Other Space Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
    public EventsBoothServicesMeetingSpaceInput otherSpaceRequirements(String value) { put("other_space_requirements", value); return this; }

    /** Room / Space Location. Optional text; up to 400 characters. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput roomSpaceLocation(String value) { put("room_space_location", value); return this; }

    /** A/V Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput avIncluded(Boolean value) { put("av_included", value); return this; }

    /** Internet Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput internetIncluded(Boolean value) { put("internet_included", value); return this; }

    /** Catering Included. Use true, false or JSON null for Not Specified. Applies to service type 20. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesMeetingSpaceInput cateringIncluded(Boolean value) { put("catering_included", value); return this; }

    /** Included Services / Amenities Details. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 20. */
    public EventsBoothServicesMeetingSpaceInput includedServicesAmenitiesDetails(String value) { put("included_services_amenities_details", value); return this; }
}
