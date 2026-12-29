// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetReservationLogisticalRecord record. */
public final class AssetReservationLogisticalRecord {
    @JsonProperty("id") private Long id;
    @JsonProperty("asset_type_id") private Integer assetTypeId;
    @JsonProperty("reservation_id") private Long reservationId;
    @JsonProperty("asset_id") private Long assetId;
    @JsonProperty("record_type_id") private Integer recordTypeId;
    @JsonProperty("record_type") private String recordType;
    @JsonProperty("record_date") private String recordDate;
    @JsonProperty("description") private String description;
    @JsonProperty("logistical_record_created_by") private UserReference logisticalRecordCreatedBy;
    @JsonProperty("logistical_record_created_timestamp") private String logisticalRecordCreatedTimestamp;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    public Integer getAssetTypeId() { return assetTypeId; }

    public Long getReservationId() { return reservationId; }

    public Long getAssetId() { return assetId; }

    public Integer getRecordTypeId() { return recordTypeId; }

    /** Can be null. */
    public String getRecordType() { return recordType; }

    /** Can be null. */
    public String getRecordDate() { return recordDate; }

    /** Can be null. */
    public String getDescription() { return description; }

    /** Can be null. */
    public UserReference getLogisticalRecordCreatedBy() { return logisticalRecordCreatedBy; }

    public String getLogisticalRecordCreatedTimestamp() { return logisticalRecordCreatedTimestamp; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
