
package com.medaina.automation.core.context;

import java.util.Set;
import java.util.Objects;

public final class ScenarioContext {

    private final String scenarioId;
    private final String scenarioName;
    private final String featureName;
    private final Set<String> tags;
    private final ScenarioState scenarioState;
    //Here we make scenariocontext can be the access point to the execution
    private final ExecutionContext executionContext;




    public ScenarioContext(
            String scenarioId,
            String scenarioName,
            String featureName,
            Set<String> tags, ExecutionContext executionContext) {

        this.scenarioId = Objects.requireNonNull(scenarioId);
        this.scenarioName = Objects.requireNonNull(scenarioName);
        this.featureName = Objects.requireNonNull(featureName);
        this.tags = Set.copyOf(tags);
        this.executionContext = Objects.requireNonNull(executionContext);
        this.scenarioState = new ScenarioState();

    }

    public String getScenarioId() {
        return scenarioId;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public String getFeatureName() {
        return featureName;
    }

    public Set<String> getTags() {
        return tags;
    }

    public ScenarioState getScenarioState() {
        return scenarioState;
    }
    //así
    public ExecutionContext getExecutionContext() {
        return executionContext;
    }
}
