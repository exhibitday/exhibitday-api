// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;

/** Values for relatedItems.list. */
public final class RelatedItemsListRequest extends RequestValues {
    /** Asset Reservations only: 1 Capital or 2 Collateral. Leave it out for every other type. */
    public RelatedItemsListRequest sourceItemAssetTypeId(Long value) { put("source_item_asset_type_id", value); return this; }

    public RelatedItemsListRequest sourceItemAssetTypeId(long value) { put("source_item_asset_type_id", value); return this; }

    /** The most links to return: a positive whole number. Leave it out to return all remaining links. */
    public RelatedItemsListRequest limit(Long value) { put("$limit", value); return this; }

    public RelatedItemsListRequest limit(long value) { put("$limit", value); return this; }

    /** How many links to skip: zero or a positive whole number; zero by default. */
    public RelatedItemsListRequest offset(Long value) { put("$offset", value); return this; }

    public RelatedItemsListRequest offset(long value) { put("$offset", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public RelatedItemsListRequest clear(String name) { put(name, null); return this; }
}
