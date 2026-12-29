package com.exhibitday;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** One page of results. Loop over it to read its records. */
public final class Page<T> implements Iterable<T> {
    @JsonProperty("records_found") private int recordsFound;
    @JsonProperty("total_records") private Integer totalRecords;
    @JsonProperty("has_more") private Boolean hasMore;
    @JsonProperty("list_type") private String listType;
    @JsonProperty("list_data") private List<T> listData;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** How many records are on this page. */
    public int getRecordsFound() { return recordsFound; }

    /** How many records match in all, or null when the API does not say. */
    public Integer getTotalRecords() { return totalRecords; }

    /** Whether there are more records after this page. */
    public boolean hasMore() { return Boolean.TRUE.equals(hasMore); }

    public String getListType() { return listType; }

    public List<T> getListData() { return listData == null ? List.of() : listData; }

    /** Anything else the API sent. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }

    @Override
    public Iterator<T> iterator() { return getListData().iterator(); }
}
