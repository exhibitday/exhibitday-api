// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's catering details. */
public final class EventsBoothServicesCateringInput extends RequestValues {
    /** Meal / Service Type. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesCateringInput serviceMealPeriod(String value) { put("service_meal_period", value); return this; }

    /** Food / Beverage / Menu Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput foodBeverageMenuRequirements(String value) { put("food_beverage_menu_requirements", value); return this; }

    /** Number of People to Serve. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesCateringInput expectedGuestCount(String value) { put("expected_guest_count", value); return this; }

    /** Service Style. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesCateringInput serviceStyle(String value) { put("service_style", value); return this; }

    /** Dietary / Allergy Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput dietaryAllergyRequirements(String value) { put("dietary_allergy_requirements", value); return this; }

    /** Serving Supplies Needed. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput servingSuppliesRequirements(String value) { put("serving_supplies_requirements", value); return this; }

    /** Equipment Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput equipmentRequirements(String value) { put("equipment_requirements", value); return this; }

    /** Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput utilityRequirements(String value) { put("utility_requirements", value); return this; }

    /** Serving / Setup Location. Optional text; up to 400 characters. Applies to service type 22. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesCateringInput serviceAreaPlacement(String value) { put("service_area_placement", value); return this; }

    /** Vendor Replenishment / Cleanup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput replenishmentServiceRequirements(String value) { put("replenishment_service_requirements", value); return this; }

    /** Vendor Service Staff Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 22. */
    public EventsBoothServicesCateringInput serviceStaffRequirements(String value) { put("service_staff_requirements", value); return this; }
}
