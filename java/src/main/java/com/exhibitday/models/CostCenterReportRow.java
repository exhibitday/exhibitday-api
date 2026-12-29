// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** CostCenterReportRow record. */
public final class CostCenterReportRow {
    @JsonProperty("cost_center_id") private Long costCenterId;
    @JsonProperty("cost_center") private String costCenter;
    @JsonProperty("expense_type") private String expenseType;
    @JsonProperty("event_id") private Long eventId;
    @JsonProperty("event_name") private String eventName;
    @JsonProperty("booth_reservation") private BigDecimal boothReservation;
    @JsonProperty("booth_services") private BigDecimal boothServices;
    @JsonProperty("attendee_registration_and_tickets") private BigDecimal attendeeRegistrationAndTickets;
    @JsonProperty("travel_reservations") private BigDecimal travelReservations;
    @JsonProperty("giveaways") private BigDecimal giveaways;
    @JsonProperty("shipments") private BigDecimal shipments;
    @JsonProperty("sponsorships") private BigDecimal sponsorships;
    @JsonProperty("event_activities") private BigDecimal eventActivities;
    @JsonProperty("misc_expenses_and_credits") private BigDecimal miscExpensesAndCredits;
    @JsonProperty("total") private BigDecimal total;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getCostCenterId() { return costCenterId; }

    /** Can be null. */
    public String getCostCenter() { return costCenter; }

    /** Can be null. */
    public String getExpenseType() { return expenseType; }

    /** Can be null. */
    public Long getEventId() { return eventId; }

    /** Can be null. */
    public String getEventName() { return eventName; }

    public BigDecimal getBoothReservation() { return boothReservation; }

    public BigDecimal getBoothServices() { return boothServices; }

    public BigDecimal getAttendeeRegistrationAndTickets() { return attendeeRegistrationAndTickets; }

    public BigDecimal getTravelReservations() { return travelReservations; }

    public BigDecimal getGiveaways() { return giveaways; }

    public BigDecimal getShipments() { return shipments; }

    public BigDecimal getSponsorships() { return sponsorships; }

    public BigDecimal getEventActivities() { return eventActivities; }

    public BigDecimal getMiscExpensesAndCredits() { return miscExpensesAndCredits; }

    public BigDecimal getTotal() { return total; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
