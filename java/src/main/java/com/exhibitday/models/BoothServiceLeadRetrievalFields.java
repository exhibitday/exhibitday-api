// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceLeadRetrievalFields record. */
public final class BoothServiceLeadRetrievalFields {
    @JsonProperty("provider_platform") private String providerPlatform;
    @JsonProperty("device_license_type") private String deviceLicenseType;
    @JsonProperty("number_of_devices_licenses") private String numberOfDevicesLicenses;
    @JsonProperty("pickup_delivery_method") private String pickupDeliveryMethod;
    @JsonProperty("training_requirements") private String trainingRequirements;
    @JsonProperty("data_export_integration_requirements") private String dataExportIntegrationRequirements;
    @JsonProperty("return_required") private Boolean returnRequired;
    @JsonProperty("return_deadline") private String returnDeadline;
    @JsonProperty("return_drop_off_instructions") private String returnDropOffInstructions;
    @JsonProperty("app_access_instructions") private String appAccessInstructions;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getProviderPlatform() { return providerPlatform; }

    /** Can be null. */
    public String getDeviceLicenseType() { return deviceLicenseType; }

    /** Can be null. */
    public String getNumberOfDevicesLicenses() { return numberOfDevicesLicenses; }

    /** Can be null. */
    public String getPickupDeliveryMethod() { return pickupDeliveryMethod; }

    /** Can be null. */
    public String getTrainingRequirements() { return trainingRequirements; }

    /** Can be null. */
    public String getDataExportIntegrationRequirements() { return dataExportIntegrationRequirements; }

    /** Can be null. */
    public Boolean getReturnRequired() { return returnRequired; }

    /** Can be null. */
    public String getReturnDeadline() { return returnDeadline; }

    /** Can be null. */
    public String getReturnDropOffInstructions() { return returnDropOffInstructions; }

    /** Can be null. */
    public String getAppAccessInstructions() { return appAccessInstructions; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
