// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's refrigeration details. */
public final class EventsBoothServicesRefrigerationInput extends RequestValues {
    /** Equipment / Items Required. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput equipmentItemsRequired(String value) { put("equipment_items_required", value); return this; }

    /** Capacity / Dimension Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesRefrigerationInput capacityDimensionRequirements(String value) { put("capacity_dimension_requirements", value); return this; }

    /** Temperature Requirements. Optional text; up to 400 characters. Applies to service type 27. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesRefrigerationInput temperatureRequirements(String value) { put("temperature_requirements", value); return this; }

    /** Power Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput powerRequirements(String value) { put("power_requirements", value); return this; }

    /** Water / Drain Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput waterDrainRequirements(String value) { put("water_drain_requirements", value); return this; }

    /** Placement / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput placementInstallationRequirements(String value) { put("placement_installation_requirements", value); return this; }

    /** Delivery / Pickup Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput deliveryPickupRequirements(String value) { put("delivery_pickup_requirements", value); return this; }

    /** Return / Cleaning Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 27. */
    public EventsBoothServicesRefrigerationInput returnCleaningRequirements(String value) { put("return_cleaning_requirements", value); return this; }
}
