// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Part of a request. */
public final class EventsShipmentsComponentsInputItem extends RequestValues {
    /** The existing component id, only on PATCH. It must belong to this Shipment. Omit it for a new component, or to match an unchanged component by all its values. */
    public EventsShipmentsComponentsInputItem id(Long value) { put("id", value); return this; }

    public EventsShipmentsComponentsInputItem id(long value) { put("id", value); return this; }

    /** An optional Shipment component type id (Shipment Item Type) from GET /v1/references/shipment_component_types. Null means Not Specified. */
    public EventsShipmentsComponentsInputItem componentTypeId(Long value) { put("component_type_id", value); return this; }

    public EventsShipmentsComponentsInputItem componentTypeId(long value) { put("component_type_id", value); return this; }

    /** Optional literal text up to 100 characters. At least one component detail must be supplied. */
    public EventsShipmentsComponentsInputItem description(String value) { put("description", value); return this; }

    /** Optional literal tracking number up to 125 characters. */
    public EventsShipmentsComponentsInputItem trackingNumber(String value) { put("tracking_number", value); return this; }

    /** Optional nonnegative length with at most two decimal places, in the workspace measurement units returned with the Shipment. */
    public EventsShipmentsComponentsInputItem dimensionsLength(BigDecimal value) { put("dimensions_length", value); return this; }

    /** Optional nonnegative width with at most two decimal places, in the workspace measurement units returned with the Shipment. */
    public EventsShipmentsComponentsInputItem dimensionsWidth(BigDecimal value) { put("dimensions_width", value); return this; }

    /** Optional nonnegative height with at most two decimal places, in the workspace measurement units returned with the Shipment. */
    public EventsShipmentsComponentsInputItem dimensionsHeight(BigDecimal value) { put("dimensions_height", value); return this; }

    /** Optional nonnegative weight with at most two decimal places, in the workspace measurement units returned with the Shipment. */
    public EventsShipmentsComponentsInputItem weight(BigDecimal value) { put("weight", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsShipmentsComponentsInputItem clear(String name) { put(name, null); return this; }
}
