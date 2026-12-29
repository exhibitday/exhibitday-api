// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Part of a request. */
public final class RelatedItemsRelatedItemsInputItem extends RequestValues {
    /** Required. The type of the record to link, from GET /v1/references/related_item_types: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration. */
    public RelatedItemsRelatedItemsInputItem relatedItemTypeId(Long value) { put("related_item_type_id", value); return this; }

    public RelatedItemsRelatedItemsInputItem relatedItemTypeId(long value) { put("related_item_type_id", value); return this; }

    /** Required. The ID of the record to link, for the type in related_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services); 4 Shipment: the Shipment ID (GET /v1/events/shipments) */
    public RelatedItemsRelatedItemsInputItem relatedItemId(Long value) { put("related_item_id", value); return this; }

    public RelatedItemsRelatedItemsInputItem relatedItemId(long value) { put("related_item_id", value); return this; }

    /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
    public RelatedItemsRelatedItemsInputItem relatedItemAssetTypeId(Long value) { put("related_item_asset_type_id", value); return this; }

    public RelatedItemsRelatedItemsInputItem relatedItemAssetTypeId(long value) { put("related_item_asset_type_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public RelatedItemsRelatedItemsInputItem clear(String name) { put(name, null); return this; }
}
