// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for events.objectives.create. */
public final class EventsObjectivesCreateRequest extends RequestValues {
    /** Required. The ID of the Event. */
    public EventsObjectivesCreateRequest eventId(Long value) { put("event_id", value); return this; }

    public EventsObjectivesCreateRequest eventId(long value) { put("event_id", value); return this; }

    /** Required. The type of Objective to add. */
    public EventsObjectivesCreateRequest objectiveTypeId(Long value) { put("objective_type_id", value); return this; }

    public EventsObjectivesCreateRequest objectiveTypeId(long value) { put("objective_type_id", value); return this; }

    /** The name of an Other Objective. */
    public EventsObjectivesCreateRequest name(String value) { put("name", value); return this; }

    /** How important this Objective is. Omit or send null for Medium. Choose an importance currently available in the workspace. */
    public EventsObjectivesCreateRequest importanceId(Long value) { put("importance_id", value); return this; }

    public EventsObjectivesCreateRequest importanceId(long value) { put("importance_id", value); return this; }

    /** How well this Objective was achieved. */
    public EventsObjectivesCreateRequest achievementRating(BigDecimal value) { put("achievement_rating", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsObjectivesCreateRequest clear(String name) { put(name, null); return this; }
}
