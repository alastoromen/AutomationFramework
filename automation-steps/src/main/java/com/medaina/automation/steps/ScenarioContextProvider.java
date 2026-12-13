package com.medaina.automation.steps;

import com.medaina.automation.core.context.ScenarioContext;

public class ScenarioContextProvider {

    private ScenarioContext scenarioContext;

    public void initialize(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    public ScenarioContext get() {
        if (scenarioContext == null) {
            throw new IllegalStateException("Scenario context has not been initialized");
        }

        return scenarioContext;
    }
}