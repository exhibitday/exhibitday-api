// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.util.List;

/** Values for assets.pullSheet.export. */
public final class AssetsPullSheetExportRequest extends RequestValues {
    /** Choose a printable Pull Sheet or an editable Word document. Omit for a PDF. Values are case-insensitive; a supplied blank, null or unsupported value is refused. */
    public AssetsPullSheetExportRequest fileFormat(String value) { put("file_format", value); return this; }

    /** An optional heading for this Pull Sheet. */
    public AssetsPullSheetExportRequest title(String value) { put("title", value); return this; }

    /** Optional special instructions printed at the top. */
    public AssetsPullSheetExportRequest instructions(String value) { put("instructions", value); return this; }

    /** Whether to include the Asset’s internal identifier. */
    public AssetsPullSheetExportRequest includeInternalIdentifier(Boolean value) { put("include_internal_identifier", value); return this; }

    /** Whether to include the type, make or model. */
    public AssetsPullSheetExportRequest includeMakeOrModel(Boolean value) { put("include_make_or_model", value); return this; }

    /** Whether to include item weight. */
    public AssetsPullSheetExportRequest includeWeight(Boolean value) { put("include_weight", value); return this; }

    /** Whether to include packaged weight. */
    public AssetsPullSheetExportRequest includePackagedWeight(Boolean value) { put("include_packaged_weight", value); return this; }

    /** Whether to include item dimensions. */
    public AssetsPullSheetExportRequest includeDimensions(Boolean value) { put("include_dimensions", value); return this; }

    /** Whether to include packaged dimensions. */
    public AssetsPullSheetExportRequest includePackagedDimensions(Boolean value) { put("include_packaged_dimensions", value); return this; }

    /** Whether to include the Storage Location. */
    public AssetsPullSheetExportRequest includeStorageLocation(Boolean value) { put("include_storage_location", value); return this; }

    /** Whether to include the storage area. */
    public AssetsPullSheetExportRequest includeStorageArea(Boolean value) { put("include_storage_area", value); return this; }

    /** Whether to include pull notes. */
    public AssetsPullSheetExportRequest includePullNotes(Boolean value) { put("include_pull_notes", value); return this; }

    /** Whether to include Shipping Logistics. */
    public AssetsPullSheetExportRequest includeShippingLogistics(Boolean value) { put("include_shipping_logistics", value); return this; }

    /** Whether to include reservation and return dates. */
    public AssetsPullSheetExportRequest includeReservationDate(Boolean value) { put("include_reservation_date", value); return this; }

    /** Whether to include reservation notes. */
    public AssetsPullSheetExportRequest includeReservationNotes(Boolean value) { put("include_reservation_notes", value); return this; }

    /** Whether to print a Pulled checkbox for each reservation and Optional Accessory. */
    public AssetsPullSheetExportRequest includePulledCheckboxes(Boolean value) { put("include_pulled_checkboxes", value); return this; }

    /** Whether to print a Returned checkbox for each reservation and Optional Accessory. */
    public AssetsPullSheetExportRequest includeReturnedCheckboxes(Boolean value) { put("include_returned_checkboxes", value); return this; }

    /** Only include selected Asset types. Send a comma-separated string or a JSON array of the IDs; omit it for both types. A supplied list must be nonempty and contain no duplicates. */
    public AssetsPullSheetExportRequest filterByAssetTypeIds(List<String> value) { put("filter_by_asset_type_ids", value); return this; }

    /** Only include these Shipping Logistics choices. */
    public AssetsPullSheetExportRequest filterByShippingLogisticsIds(List<String> value) { put("filter_by_shipping_logistics_ids", value); return this; }

    /** Only include selected reservations associated with these Storage Location IDs. */
    public AssetsPullSheetExportRequest filterByStorageLocationIds(List<String> value) { put("filter_by_storage_location_ids", value); return this; }

    /** Only include reservations matching any selected marker. Send comma-separated choices or a JSON array of them; omit this filter to include all markers. Values are case-insensitive; a supplied list must be nonempty and contain no duplicates. */
    public AssetsPullSheetExportRequest flags(String value) { put("flags", value); return this; }
}
