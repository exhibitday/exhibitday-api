// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.models;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PlaybookMealBreakFields record. */
public final class PlaybookMealBreakFields {
    @JsonProperty("purpose_id") private Long purposeId;
    @JsonProperty("host_or_sponsor") private String hostOrSponsor;
    @JsonProperty("reservation_status_id") private Long reservationStatusId;
    @JsonProperty("reservation_name") private String reservationName;
    @JsonProperty("reservation_number") private String reservationNumber;
    @JsonProperty("party_size") private String partySize;
    @JsonProperty("dietary_requirements") private String dietaryRequirements;
    @JsonProperty("restaurant_contact_name") private String restaurantContactName;
    @JsonProperty("restaurant_contact_phone") private String restaurantContactPhone;
    @JsonProperty("seating_arrangement_id") private Long seatingArrangementId;
    @JsonProperty("guests_attendees") private String guestsAttendees;
    @JsonProperty("reservation_deadline") private String reservationDeadline;
    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    /** Can be null. */
    public Long getPurposeId() { return purposeId; }

    /** Can be null. */
    public String getHostOrSponsor() { return hostOrSponsor; }

    /** Can be null. */
    public Long getReservationStatusId() { return reservationStatusId; }

    /** Can be null. */
    public String getReservationName() { return reservationName; }

    /** Can be null. */
    public String getReservationNumber() { return reservationNumber; }

    /** Can be null. */
    public String getPartySize() { return partySize; }

    /** Can be null. */
    public String getDietaryRequirements() { return dietaryRequirements; }

    /** Can be null. */
    public String getRestaurantContactName() { return restaurantContactName; }

    /** Can be null. */
    public String getRestaurantContactPhone() { return restaurantContactPhone; }

    /** Can be null. */
    public Long getSeatingArrangementId() { return seatingArrangementId; }

    /** Can be null. */
    public String getGuestsAttendees() { return guestsAttendees; }

    /** Can be null. */
    public String getReservationDeadline() { return reservationDeadline; }

    /** Anything the API sent that this version of the library does not know. */
    public Map<String, JsonNode> getAdditionalProperties() { return additionalProperties; }

    @JsonAnySetter
    void add(String name, JsonNode value) { additionalProperties.put(name, value); }
}
