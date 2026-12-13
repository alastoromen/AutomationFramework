package com.medaina.automation.core.context;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class ScenarioState {

    private final Map<String, Object> values = new HashMap<>();

    public void set(String key, Object value) {
        Objects.requireNonNull(key, "Key cannot be null");
        if (key.isBlank()) {
            throw new IllegalArgumentException("Key cannot be blank");
        }

        values.put(key, value);
    }

    public Object get(String key) {
        return values.get(key);
    }

    public boolean contains(String key) {
        return values.containsKey(key);
    }

    public void remove(String key) {
        values.remove(key);
    }

    public void clear() {
        values.clear();
    }
}
