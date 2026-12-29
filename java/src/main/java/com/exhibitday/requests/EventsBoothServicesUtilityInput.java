// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's utility details. */
public final class EventsBoothServicesUtilityInput extends RequestValues {
    /** Number of Outlets / Power Drops. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput quantity(String value) { put("quantity", value); return this; }

    /** Power Connection Location(s). Optional text; up to 400 characters. Applies to service types 8, 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput serviceLocation(String value) { put("service_location", value); return this; }

    /** Power Drop / Installation Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26. */
    public EventsBoothServicesUtilityInput installationRequirements(String value) { put("installation_requirements", value); return this; }

    /** Equipment Being Powered. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service types 8, 9, 17, 18, 26. */
    public EventsBoothServicesUtilityInput equipmentServed(String value) { put("equipment_served", value); return this; }

    /** Service / Outlet Type. Optional text; up to 400 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput serviceOutletType(String value) { put("service_outlet_type", value); return this; }

    /** Voltage (V). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput voltage(String value) { put("voltage", value); return this; }

    /** Amperage (A). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput amperage(String value) { put("amperage", value); return this; }

    /** Power Distribution Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 8. */
    public EventsBoothServicesUtilityInput distributionPowerRequirements(String value) { put("distribution_power_requirements", value); return this; }

    /** Water Service Type. Optional text; up to 400 characters. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput waterServiceType(String value) { put("water_service_type", value); return this; }

    /** Water Supply Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput supplyRequired(Boolean value) { put("supply_required", value); return this; }

    /** Drain Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 9. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput drainRequired(Boolean value) { put("drain_required", value); return this; }

    /** Connection Type. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput connectionType(String value) { put("connection_type", value); return this; }

    /** Number of Water / Drain Connections. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service types 9, 17, 18, 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput numberOfConnections(String value) { put("number_of_connections", value); return this; }

    /** Bandwidth / Speed Requirement. Optional text; up to 400 characters. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput bandwidthRequirement(String value) { put("bandwidth_requirement", value); return this; }

    /** Dedicated Connection Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput dedicatedConnectionRequired(Boolean value) { put("dedicated_connection_required", value); return this; }

    /** Static IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput staticIpRequired(Boolean value) { put("static_ip_required", value); return this; }

    /** Public IP Required. Use true, false or JSON null for Not Specified. Applies to service type 18. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput publicIpRequired(Boolean value) { put("public_ip_required", value); return this; }

    /** Utility Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 17. */
    public EventsBoothServicesUtilityInput utilityRequirements(String value) { put("utility_requirements", value); return this; }

    /** Water Supply Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
    public EventsBoothServicesUtilityInput supplyConnectionRequirements(String value) { put("supply_connection_requirements", value); return this; }

    /** Drain Connection Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
    public EventsBoothServicesUtilityInput drainConnectionRequirements(String value) { put("drain_connection_requirements", value); return this; }

    /** Pressure / Flow Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 9. */
    public EventsBoothServicesUtilityInput pressureFlowRequirements(String value) { put("pressure_flow_requirements", value); return this; }

    /** Utility Type. Optional text; up to 400 characters. Applies to service type 17. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput utilityType(String value) { put("utility_type", value); return this; }

    /** 24-Hour Power Required. Use true, false or JSON null for Not Specified. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput twentyFourHourPowerRequired(Boolean value) { put("twenty_four_hour_power_required", value); return this; }

    /** Required Air Pressure. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput requiredAirPressure(String value) { put("required_air_pressure", value); return this; }

    /** Required Airflow. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput requiredAirflow(String value) { put("required_airflow", value); return this; }

    /** Air Supply Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 26. */
    public EventsBoothServicesUtilityInput airSupplyRequirements(String value) { put("air_supply_requirements", value); return this; }

    /** Service Power Rating (W / kW). Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 8. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesUtilityInput servicePowerRating(String value) { put("service_power_rating", value); return this; }

    /** Connection Size / Type. Optional text; up to 300 characters. Applies to service type 26. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. The text "null" inside a detail object is ordinary text. */
    public EventsBoothServicesUtilityInput airConnectionSizeType(String value) { put("air_connection_size_type", value); return this; }
}
