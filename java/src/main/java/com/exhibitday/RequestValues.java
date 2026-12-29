package com.exhibitday;

import com.fasterxml.jackson.annotation.JsonValue;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Base class for the values you send. Only values you set are sent. Setting a value to null is different from leaving
 * it out: null clears a saved value.
 */
public abstract class RequestValues {
    private final Map<String, Object> values = new LinkedHashMap<>();

    protected final void put(String name, Object value) {
        values.put(name, value instanceof LocalDate ? value.toString() : value);
    }

    /** The values set so far, by their API names. */
    @JsonValue
    public final Map<String, Object> asMap() { return new LinkedHashMap<>(values); }

    /** For the library's own use: checks that these values are set. */
    public final void require(String... names) {
        List<String> missing = new ArrayList<>();
        for (String name : names) if (!values.containsKey(name)) missing.add(name);
        if (!missing.isEmpty()) throw new IllegalArgumentException("Set these first: " + String.join(", ", missing) + ".");
    }
}
