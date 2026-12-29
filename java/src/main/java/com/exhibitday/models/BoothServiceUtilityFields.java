// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceUtilityFields record. */
public final class BoothServiceUtilityFields {
    @JsonProperty("quantity") private String quantity;
    @JsonProperty("service_location") private String serviceLocation;
    @JsonProperty("installation_requirements") private String installationRequirements;
    @JsonProperty("equipment_served") private String equipmentServed;
    @JsonProperty("service_outlet_type") private String serviceOutletType;
    @JsonProperty("voltage") private String voltage;
    @JsonProperty("amperage") private String amperage;
    @JsonProperty("distribution_power_requirements") private String distributionPowerRequirements;
    @JsonProperty("water_service_type") private String waterServiceType;
    @JsonProperty("supply_required") private Boolean supplyRequired;
    @JsonProperty("drain_required") private Boolean drainRequired;
    @JsonProperty("connection_type") private String connectionType;
    @JsonProperty("number_of_connections") private String numberOfConnections;
    @JsonProperty("bandwidth_requirement") private String bandwidthRequirement;
    @JsonProperty("dedicated_connection_required") private Boolean dedicatedConnectionRequired;
    @JsonProperty("static_ip_required") private Boolean staticIpRequired;
    @JsonProperty("public_ip_required") private Boolean publicIpRequired;
    @JsonProperty("utility_requirements") private String utilityRequirements;
    @JsonProperty("supply_connection_requirements") private String supplyConnectionRequirements;
    @JsonProperty("drain_connection_requirements") private String drainConnectionRequirements;
    @JsonProperty("pressure_flow_requirements") private String pressureFlowRequirements;
    @JsonProperty("utility_type") private String utilityType;
    @JsonProperty("twenty_four_hour_power_required") private Boolean twentyFourHourPowerRequired;
    @JsonProperty("required_air_pressure") private String requiredAirPressure;
    @JsonProperty("required_airflow") private String requiredAirflow;
    @JsonProperty("air_supply_requirements") private String airSupplyRequirements;
    @JsonProperty("service_power_rating") private String servicePowerRating;
    @JsonProperty("air_connection_size_type") private String airConnectionSizeType;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getQuantity() { return quantity; }

    /** Can be null. */
    public String getServiceLocation() { return serviceLocation; }

    /** Can be null. */
    public String getInstallationRequirements() { return installationRequirements; }

    /** Can be null. */
    public String getEquipmentServed() { return equipmentServed; }

    /** Can be null. */
    public String getServiceOutletType() { return serviceOutletType; }

    /** Can be null. */
    public String getVoltage() { return voltage; }

    /** Can be null. */
    public String getAmperage() { return amperage; }

    /** Can be null. */
    public String getDistributionPowerRequirements() { return distributionPowerRequirements; }

    /** Can be null. */
    public String getWaterServiceType() { return waterServiceType; }

    /** Can be null. */
    public Boolean getSupplyRequired() { return supplyRequired; }

    /** Can be null. */
    public Boolean getDrainRequired() { return drainRequired; }

    /** Can be null. */
    public String getConnectionType() { return connectionType; }

    /** Can be null. */
    public String getNumberOfConnections() { return numberOfConnections; }

    /** Can be null. */
    public String getBandwidthRequirement() { return bandwidthRequirement; }

    /** Can be null. */
    public Boolean getDedicatedConnectionRequired() { return dedicatedConnectionRequired; }

    /** Can be null. */
    public Boolean getStaticIpRequired() { return staticIpRequired; }

    /** Can be null. */
    public Boolean getPublicIpRequired() { return publicIpRequired; }

    /** Can be null. */
    public String getUtilityRequirements() { return utilityRequirements; }

    /** Can be null. */
    public String getSupplyConnectionRequirements() { return supplyConnectionRequirements; }

    /** Can be null. */
    public String getDrainConnectionRequirements() { return drainConnectionRequirements; }

    /** Can be null. */
    public String getPressureFlowRequirements() { return pressureFlowRequirements; }

    /** Can be null. */
    public String getUtilityType() { return utilityType; }

    /** Can be null. */
    public Boolean getTwentyFourHourPowerRequired() { return twentyFourHourPowerRequired; }

    /** Can be null. */
    public String getRequiredAirPressure() { return requiredAirPressure; }

    /** Can be null. */
    public String getRequiredAirflow() { return requiredAirflow; }

    /** Can be null. */
    public String getAirSupplyRequirements() { return airSupplyRequirements; }

    /** Can be null. */
    public String getServicePowerRating() { return servicePowerRating; }

    /** Can be null. */
    public String getAirConnectionSizeType() { return airConnectionSizeType; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
