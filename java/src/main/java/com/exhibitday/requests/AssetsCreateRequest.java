// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.util.List;

/** Values for assets.create. */
public final class AssetsCreateRequest extends RequestValues {
    /** Required. The type of Asset to create. Capital tracks one item; Collateral tracks quantities. The new Asset is Active, and its type cannot be changed later. */
    public AssetsCreateRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsCreateRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** The Asset name. */
    public AssetsCreateRequest name(String value) { put("name", value); return this; }

    /** The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused. */
    public AssetsCreateRequest defaultStorageLocationId(Long value) { put("default_storage_location_id", value); return this; }

    public AssetsCreateRequest defaultStorageLocationId(long value) { put("default_storage_location_id", value); return this; }

    /** For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Omit to use your workspace default for Capital. Collateral always uses Liberal; any other value is refused. */
    public AssetsCreateRequest assetReservationPolicyId(Long value) { put("asset_reservation_policy_id", value); return this; }

    public AssetsCreateRequest assetReservationPolicyId(long value) { put("asset_reservation_policy_id", value); return this; }

    /** Your internal identifier for the Asset. */
    public AssetsCreateRequest internalIdentifier(String value) { put("internal_identifier", value); return this; }

    /** The Asset’s type, make or model. */
    public AssetsCreateRequest makeOrModel(String value) { put("make_or_model", value); return this; }

    /** The Asset description as plain text. */
    public AssetsCreateRequest description(String value) { put("description", value); return this; }

    /** A more specific storage area, such as a shelf or bin. */
    public AssetsCreateRequest storageArea(String value) { put("storage_area", value); return this; }

    /** Plain-text instructions for preparing or pulling this Asset. */
    public AssetsCreateRequest pullNotes(String value) { put("pull_notes", value); return this; }

    /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public AssetsCreateRequest cost(AssetCostInput value) { put("cost", value); return this; }

    /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public AssetsCreateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The unpackaged length. */
    public AssetsCreateRequest dimensionsLength(BigDecimal value) { put("dimensions_length", value); return this; }

    /** The unpackaged width. */
    public AssetsCreateRequest dimensionsWidth(BigDecimal value) { put("dimensions_width", value); return this; }

    /** The unpackaged height. */
    public AssetsCreateRequest dimensionsHeight(BigDecimal value) { put("dimensions_height", value); return this; }

    /** Notes about the unpackaged dimensions. */
    public AssetsCreateRequest dimensionsNotes(String value) { put("dimensions_notes", value); return this; }

    /** The packaged length. */
    public AssetsCreateRequest dimensionsPackagedLength(BigDecimal value) { put("dimensions_packaged_length", value); return this; }

    /** The packaged width. */
    public AssetsCreateRequest dimensionsPackagedWidth(BigDecimal value) { put("dimensions_packaged_width", value); return this; }

    /** The packaged height. */
    public AssetsCreateRequest dimensionsPackagedHeight(BigDecimal value) { put("dimensions_packaged_height", value); return this; }

    /** Notes about the packaged dimensions. */
    public AssetsCreateRequest dimensionsPackagedNotes(String value) { put("dimensions_packaged_notes", value); return this; }

    /** The unpackaged weight. */
    public AssetsCreateRequest weight(BigDecimal value) { put("weight", value); return this; }

    /** Notes about the unpackaged weight. */
    public AssetsCreateRequest weightNotes(String value) { put("weight_notes", value); return this; }

    /** The packaged weight. */
    public AssetsCreateRequest weightPackaged(BigDecimal value) { put("weight_packaged", value); return this; }

    /** Notes about the packaged weight. */
    public AssetsCreateRequest weightPackagedNotes(String value) { put("weight_packaged_notes", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsCreateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsCreateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsCreateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsCreateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsCreateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** The complete list of tags for this Asset. */
    public AssetsCreateRequest tags(List<String> value) { put("tags", value); return this; }

    /** Sets a custom field by its ID. Null clears it. */
    public AssetsCreateRequest customField(long id, Object value) { put("custom_" + id, value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsCreateRequest clear(String name) { put(name, null); return this; }
}
