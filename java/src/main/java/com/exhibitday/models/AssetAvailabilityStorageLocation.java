// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AssetAvailabilityStorageLocation record. */
public final class AssetAvailabilityStorageLocation {
    @JsonProperty("id") private Long id;
    @JsonProperty("name") private String name;
    @JsonProperty("address_display_name") private String addressDisplayName;
    @JsonProperty("quantity_available_in_storage") private Integer quantityAvailableInStorage;
    @JsonProperty("projected_future_balance") private Integer projectedFutureBalance;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    public Long getId() { return id; }

    /** Can be null. */
    public String getName() { return name; }

    /** Can be null. */
    public String getAddressDisplayName() { return addressDisplayName; }

    public Integer getQuantityAvailableInStorage() { return quantityAvailableInStorage; }

    public Integer getProjectedFutureBalance() { return projectedFutureBalance; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
