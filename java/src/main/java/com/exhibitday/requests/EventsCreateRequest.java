// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;
import java.time.LocalDate;

/** Values for events.create. */
public final class EventsCreateRequest extends RequestValues {
    /** Required. The name of the new Event. */
    public EventsCreateRequest name(String value) { put("name", value); return this; }

    /** Required. The Event's start date. */
    public EventsCreateRequest startDate(String value) { put("start_date", value); return this; }

    /** Required. The Event's start date. */
    public EventsCreateRequest startDate(LocalDate value) { put("start_date", value); return this; }

    /** Required. The Event's end date. */
    public EventsCreateRequest endDate(String value) { put("end_date", value); return this; }

    /** Required. The Event's end date. */
    public EventsCreateRequest endDate(LocalDate value) { put("end_date", value); return this; }

    /** The Event format. Omit, leave blank or send JSON `null` to use In-Person. Named formats are also accepted; spaces, hyphens and underscores in a name are ignored. */
    public EventsCreateRequest formatId(Long value) { put("format_id", value); return this; }

    public EventsCreateRequest formatId(long value) { put("format_id", value); return this; }

    /** The Event's Participation Status ID. */
    public EventsCreateRequest participationTypeId(Long value) { put("participation_type_id", value); return this; }

    public EventsCreateRequest participationTypeId(long value) { put("participation_type_id", value); return this; }

    /** The Event's star rating. Omit, leave blank or send JSON `null` to create it with no stars. Forms such as `3 stars`, `3-star` or `3_star` are also accepted. */
    public EventsCreateRequest starRating(BigDecimal value) { put("star_rating", value); return this; }

    /** The new Event's tags, as a comma-separated list or a JSON array of names. */
    public EventsCreateRequest tags(String value) { put("tags", value); return this; }

    /** The Booth tab reservation status. */
    public EventsCreateRequest boothReservationStatusId(Long value) { put("booth_reservation_status_id", value); return this; }

    public EventsCreateRequest boothReservationStatusId(long value) { put("booth_reservation_status_id", value); return this; }

    /** The Booth tab reserve-by date. */
    public EventsCreateRequest boothReserveByDate(String value) { put("booth_reserve_by_date", value); return this; }

    /** The Booth tab reserve-by date. */
    public EventsCreateRequest boothReserveByDate(LocalDate value) { put("booth_reserve_by_date", value); return this; }

    /** The Booth tab date reserved. */
    public EventsCreateRequest boothDateReserved(String value) { put("booth_date_reserved", value); return this; }

    /** The Booth tab date reserved. */
    public EventsCreateRequest boothDateReserved(LocalDate value) { put("booth_date_reserved", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsCreateRequest integrationMetadataField1(String value) { put("integration_metadata_field_1", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsCreateRequest integrationMetadataField2(String value) { put("integration_metadata_field_2", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsCreateRequest integrationMetadataField3(String value) { put("integration_metadata_field_3", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsCreateRequest integrationMetadataField4(String value) { put("integration_metadata_field_4", value); return this; }

    /** Your integration's own text about this Event. */
    public EventsCreateRequest integrationMetadataField5(String value) { put("integration_metadata_field_5", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsCreateRequest clear(String name) { put(name, null); return this; }
}
