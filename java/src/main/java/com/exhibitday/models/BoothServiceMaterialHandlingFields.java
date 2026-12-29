// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** BoothServiceMaterialHandlingFields record. */
public final class BoothServiceMaterialHandlingFields {
    @JsonProperty("material_freight_description") private String materialFreightDescription;
    @JsonProperty("number_of_pieces") private String numberOfPieces;
    @JsonProperty("estimated_weight") private String estimatedWeight;
    @JsonProperty("freight_handling_classification") private String freightHandlingClassification;
    @JsonProperty("freight_routing_id") private Long freightRoutingId;
    @JsonProperty("empty_container_storage_required") private Boolean emptyContainerStorageRequired;
    @JsonProperty("return_handling_required") private Boolean returnHandlingRequired;
    @JsonProperty("special_equipment_handling_requirements") private String specialEquipmentHandlingRequirements;
    @JsonProperty("storage_retrieval_requirements") private String storageRetrievalRequirements;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public String getMaterialFreightDescription() { return materialFreightDescription; }

    /** Can be null. */
    public String getNumberOfPieces() { return numberOfPieces; }

    /** Can be null. */
    public String getEstimatedWeight() { return estimatedWeight; }

    /** Can be null. */
    public String getFreightHandlingClassification() { return freightHandlingClassification; }

    /** Can be null. */
    public Long getFreightRoutingId() { return freightRoutingId; }

    /** Can be null. */
    public Boolean getEmptyContainerStorageRequired() { return emptyContainerStorageRequired; }

    /** Can be null. */
    public Boolean getReturnHandlingRequired() { return returnHandlingRequired; }

    /** Can be null. */
    public String getSpecialEquipmentHandlingRequirements() { return specialEquipmentHandlingRequirements; }

    /** Can be null. */
    public String getStorageRetrievalRequirements() { return storageRetrievalRequirements; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
