package com.medaina.automation.core.context;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScenarioStateTest {

    @Test
    void shouldStoreAndRetrieveValues() {
        ScenarioState state = new ScenarioState();

        state.set("username", "admin");

        assertTrue(state.contains("username"));
        assertEquals("admin", state.get("username"));
    }
    @Test
    void shouldRemoveValues() {
        ScenarioState state = new ScenarioState();
        state.set("username", "admin");

        state.remove("username");

        assertFalse(state.contains("username"));
    }
    @Test
    void shouldClearAllValues() {
        ScenarioState state = new ScenarioState();
        state.set("username", "admin");
        state.set("password", "secret");

        state.clear();

        assertFalse(state.contains("username"));
        assertFalse(state.contains("password"));
        assertTrue(state.get("username") == null);
    }
}