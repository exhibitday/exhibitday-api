// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.time.LocalDate;

/** Part of a request. */
public final class EventsDatesDatesInputItem extends RequestValues {
    /** Required.  */
    public EventsDatesDatesInputItem date(String value) { put("date", value); return this; }

    /** Required.  */
    public EventsDatesDatesInputItem date(LocalDate value) { put("date", value); return this; }

    public EventsDatesDatesInputItem startTime(String value) { put("start_time", value); return this; }

    public EventsDatesDatesInputItem endTime(String value) { put("end_time", value); return this; }

    public EventsDatesDatesInputItem timezone(String value) { put("timezone", value); return this; }

    public EventsDatesDatesInputItem description(String value) { put("description", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsDatesDatesInputItem clear(String name) { put(name, null); return this; }
}
