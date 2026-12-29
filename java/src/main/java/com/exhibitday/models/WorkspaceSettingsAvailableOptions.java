// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** WorkspaceSettingsAvailableOptions record. */
public final class WorkspaceSettingsAvailableOptions {
    @JsonProperty("currencies") private List<WorkspaceSettingsCurrencyOption> currencies;
    @JsonProperty("timezones") private List<WorkspaceSettingsTimezoneOption> timezones;
    @JsonProperty("fiscal_year_start_months") private List<WorkspaceSettingsMonthOption> fiscalYearStartMonths;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public List<WorkspaceSettingsCurrencyOption> getCurrencies() { return currencies; }

    /** Can be null. */
    public List<WorkspaceSettingsTimezoneOption> getTimezones() { return timezones; }

    /** Can be null. */
    public List<WorkspaceSettingsMonthOption> getFiscalYearStartMonths() { return fiscalYearStartMonths; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
