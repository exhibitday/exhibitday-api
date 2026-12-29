// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for relatedItems.create. */
public final class RelatedItemsCreateRequest extends RequestValues {
    /** Required. The type of the record you are linking from: 1 Task, 2 Playbook Activity, 3 Booth Service, 4 Shipment, 5 Asset Reservation, 6 Giveaway, 7 Sponsorship, 8 Misc. Expense / Credit, 9 Travel Reservation, 10 Attendee / Registration. */
    public RelatedItemsCreateRequest sourceItemTypeId(Long value) { put("source_item_type_id", value); return this; }

    public RelatedItemsCreateRequest sourceItemTypeId(long value) { put("source_item_type_id", value); return this; }

    /** Required. The ID of the record you are linking from, for the type in source_item_type_id: 1 Task: the Task ID (GET /v1/tasks); 2 Playbook Activity: the Playbook Activity ID (GET /v1/events/playbook_activities); 3 Booth Service: the Booth Service ID (GET /v1/events/booth_services) */
    public RelatedItemsCreateRequest sourceItemId(Long value) { put("source_item_id", value); return this; }

    public RelatedItemsCreateRequest sourceItemId(long value) { put("source_item_id", value); return this; }

    /** Required. The record or records to link: one JSON object or a JSON array of up to 100 objects, each with related_item_type_id, related_item_id and, for Asset Reservations only, related_item_asset_type_id (1 Capital, 2 Collateral). */
    public RelatedItemsCreateRequest relatedItems(List<RelatedItemsRelatedItemsInputItem> value) { put("related_items", value); return this; }

    /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
    public RelatedItemsCreateRequest sourceItemAssetTypeId(Long value) { put("source_item_asset_type_id", value); return this; }

    public RelatedItemsCreateRequest sourceItemAssetTypeId(long value) { put("source_item_asset_type_id", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public RelatedItemsCreateRequest clear(String name) { put(name, null); return this; }
}
