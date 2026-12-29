// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** The service's material handling details. */
public final class EventsBoothServicesMaterialHandlingInput extends RequestValues {
    /** Material / Freight Description. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
    public EventsBoothServicesMaterialHandlingInput materialFreightDescription(String value) { put("material_freight_description", value); return this; }

    /** Number of Pieces. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMaterialHandlingInput numberOfPieces(String value) { put("number_of_pieces", value); return this; }

    /** Estimated Total Weight. Free-text quantity, such as 2-3 or Approx. 500; up to 150 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMaterialHandlingInput estimatedWeight(String value) { put("estimated_weight", value); return this; }

    /** Freight Packaging / Handling Category. Optional text; up to 400 characters. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMaterialHandlingInput freightHandlingClassification(String value) { put("freight_handling_classification", value); return this; }

    /** Inbound Freight Route. Send a JSON integer, or JSON null to clear the choice when the field applies. The service type and its controlling choices determine whether the field is used. With $ignore_params_with_empty_values=true, a JSON null member is ignored. Quoted values and empty strings are refused. */
    public EventsBoothServicesMaterialHandlingInput freightRoutingId(Long value) { put("freight_routing_id", value); return this; }

    public EventsBoothServicesMaterialHandlingInput freightRoutingId(long value) { put("freight_routing_id", value); return this; }

    /** Empty Container Storage Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMaterialHandlingInput emptyContainerStorageRequired(Boolean value) { put("empty_container_storage_required", value); return this; }

    /** Outbound Handling Required. Use true, false or JSON null for Not Specified. Applies to service type 10. JSON null or an empty string leaves an applicable text field empty. With $ignore_params_with_empty_values=true, empty strings and JSON null members are ignored. */
    public EventsBoothServicesMaterialHandlingInput returnHandlingRequired(Boolean value) { put("return_handling_required", value); return this; }

    /** Special Equipment / Handling Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
    public EventsBoothServicesMaterialHandlingInput specialEquipmentHandlingRequirements(String value) { put("special_equipment_handling_requirements", value); return this; }

    /** Storage / Retrieval Requirements. Optional plain text with line breaks. Both saved text and its ExhibitDay editor count must fit within 30,000 characters, including formatting. Existing over-limit text may be kept or shortened, but cannot grow. Applies to service type 10. */
    public EventsBoothServicesMaterialHandlingInput storageRetrievalRequirements(String value) { put("storage_retrieval_requirements", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsBoothServicesMaterialHandlingInput clear(String name) { put(name, null); return this; }
}
