// Generated from https://api.exhibitday.com/openapi.json by generator/generate.py. Do not edit by hand.
package com.exhibitday.requests;

import com.exhibitday.RequestValues;
import java.math.BigDecimal;

/** Values for events.objectives.update. */
public final class EventsObjectivesUpdateRequest extends RequestValues {
    /** Required. The ID of the Event Objective. */
    public EventsObjectivesUpdateRequest id(Long value) { put("id", value); return this; }

    public EventsObjectivesUpdateRequest id(long value) { put("id", value); return this; }

    /** How important this Objective is. Omit or leave blank to keep it; null cannot clear it. Choose an importance currently available in the workspace. */
    public EventsObjectivesUpdateRequest importanceId(Long value) { put("importance_id", value); return this; }

    public EventsObjectivesUpdateRequest importanceId(long value) { put("importance_id", value); return this; }

    /** How well this Objective was achieved. */
    public EventsObjectivesUpdateRequest achievementRating(BigDecimal value) { put("achievement_rating", value); return this; }

    /** The record_revision from a previous read of this Objective. */
    public EventsObjectivesUpdateRequest expectedRevision(String value) { put("expected_revision", value); return this; }

    /** Sends null for one value, by its API name, which clears what is saved. */
    public EventsObjectivesUpdateRequest clear(String name) { put(name, null); return this; }
}
