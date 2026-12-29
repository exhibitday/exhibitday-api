// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.util.List;

/** Values for assets.update. */
public final class AssetsUpdateRequest extends RequestValues {
    /** Required. The ID of the Asset to update. */
    public AssetsUpdateRequest id(Long value) { put("id", value); return this; }

    public AssetsUpdateRequest id(long value) { put("id", value); return this; }

    /** Optionally confirm the existing Asset type. Capital tracks one item; Collateral tracks quantities. If supplied, it must match; the type cannot be changed or cleared. */
    public AssetsUpdateRequest assetTypeId(Long value) { put("asset_type_id", value); return this; }

    public AssetsUpdateRequest assetTypeId(long value) { put("asset_type_id", value); return this; }

    /** The Asset name. */
    public AssetsUpdateRequest name(String value) { put("name", value); return this; }

    /** The default Storage Location for a Capital Asset. Collateral doesn't have one; a value sent for Collateral is refused. */
    public AssetsUpdateRequest defaultStorageLocationId(Long value) { put("default_storage_location_id", value); return this; }

    public AssetsUpdateRequest defaultStorageLocationId(long value) { put("default_storage_location_id", value); return this; }

    /** For Capital, Strict blocks every day of an existing reservation, including checkout and return; Moderate allows those first and last days; Liberal allows overlaps. Collateral only accepts Liberal. Omit to keep the current policy. It cannot be cleared. */
    public AssetsUpdateRequest assetReservationPolicyId(Long value) { put("asset_reservation_policy_id", value); return this; }

    public AssetsUpdateRequest assetReservationPolicyId(long value) { put("asset_reservation_policy_id", value); return this; }

    /** Your internal identifier for the Asset. */
    public AssetsUpdateRequest internalIdentifier(String value) { put("internal_identifier", value); return this; }

    /** The Asset’s type, make or model. */
    public AssetsUpdateRequest makeOrModel(String value) { put("make_or_model", value); return this; }

    /** The Asset description as plain text. */
    public AssetsUpdateRequest description(String value) { put("description", value); return this; }

    /** A more specific storage area, such as a shelf or bin. */
    public AssetsUpdateRequest storageArea(String value) { put("storage_area", value); return this; }

    /** Plain-text instructions for preparing or pulling this Asset. */
    public AssetsUpdateRequest pullNotes(String value) { put("pull_notes", value); return this; }

    /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public AssetsUpdateRequest cost(AssetCostInput value) { put("cost", value); return this; }

    /** The Asset cost, as a number or an object containing amount. [Record Costs and Split Them Across Cost Centers](https://api.exhibitday.com/Help/V1?guide=entering-costs). */
    public AssetsUpdateRequest cost(BigDecimal value) { put("cost", value); return this; }

    /** The unpackaged length. */
    public AssetsUpdateRequest dimensionsLength(BigDecimal value) { put("dimensions_length", value); return this; }

    /** The unpackaged width. */
    public AssetsUpdateRequest dimensionsWidth(BigDecimal value) { put("dimensions_width", value); return this; }

    /** The unpackaged height. */
    public AssetsUpdateRequest dimensionsHeight(BigDecimal value) { put("dimensions_height", value); return this; }

    /** Notes about the unpackaged dimensions. */
    public AssetsUpdateRequest dimensionsNotes(String value) { put("dimensions_notes", value); return this; }

    /** The packaged length. */
    public AssetsUpdateRequest dimensionsPackagedLength(BigDecimal value) { put("dimensions_packaged_length", value); return this; }

    /** The packaged width. */
    public AssetsUpdateRequest dimensionsPackagedWidth(BigDecimal value) { put("dimensions_packaged_width", value); return this; }

    /** The packaged height. */
    public AssetsUpdateRequest dimensionsPackagedHeight(BigDecimal value) { put("dimensions_packaged_height", value); return this; }

    /** Notes about the packaged dimensions. */
    public AssetsUpdateRequest dimensionsPackagedNotes(String value) { put("dimensions_packaged_notes", value); return this; }

    /** The unpackaged weight. */
    public AssetsUpdateRequest weight(BigDecimal value) { put("weight", value); return this; }

    /** Notes about the unpackaged weight. */
    public AssetsUpdateRequest weightNotes(String value) { put("weight_notes", value); return this; }

    /** The packaged weight. */
    public AssetsUpdateRequest weightPackaged(BigDecimal value) { put("weight_packaged", value); return this; }

    /** Notes about the packaged weight. */
    public AssetsUpdateRequest weightPackagedNotes(String value) { put("weight_packaged_notes", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsUpdateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsUpdateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsUpdateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsUpdateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** A text value for your integration, such as an ID from another system. */
    public AssetsUpdateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** The complete list of tags for this Asset. */
    public AssetsUpdateRequest tags(List<String> value) { put("tags", value); return this; }

    /** The record_revision returned when you retrieved this record. Include it to avoid overwriting someone else's changes. Omit it to skip this check. */
    public AssetsUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sets a custom field by its ID. Null clears it. */
    public AssetsUpdateRequest customField(long id, Object value) { put("custom_" + id, value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public AssetsUpdateRequest clear(String name) { put(name, null); return this; }
}
