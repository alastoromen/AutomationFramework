package com.medaina.automation.steps;

import com.medaina.automation.core.browser.BrowserSessionManager;
import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.config.BrowserConfigProvider;
import com.medaina.automation.core.context.ExecutionContext;
import com.medaina.automation.core.context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.util.Set;
import io.cucumber.java.AfterAll;

public class ScenarioHooks {

    private static final String BROWSER_STATE_KEY = "browser";

    private final ScenarioContextProvider contextProvider;
    private final BrowserSessionManager browserSessionManager =
            BrowserSessionManagerHolder.getInstance();
    private final BrowserConfigProvider browserConfigProvider;

    public ScenarioHooks(
            ScenarioContextProvider contextProvider,
            BrowserConfigProvider browserConfigProvider
    ) {
        this.contextProvider = contextProvider;
        this.browserConfigProvider = browserConfigProvider;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        ExecutionContext executionContext = new ExecutionContext();
        executionContext.initialize();
        executionContext.start();

        ScenarioContext scenarioContext = new ScenarioContext(
                scenario.getId(),
                scenario.getName(),
                scenario.getUri().toString(),
                Set.copyOf(scenario.getSourceTagNames()),
                executionContext
        );

        contextProvider.initialize(scenarioContext);

        BrowserConfig browserConfig = browserConfigProvider.getConfig();

        scenarioContext.getScenarioState().set(
                BROWSER_STATE_KEY,
                browserSessionManager.getBrowser(scenario.getId(), browserConfig)
        );
    }

    @After
    public void afterScenario(Scenario scenario) {
        ScenarioContext scenarioContext = contextProvider.get();
        ExecutionContext executionContext = scenarioContext.getExecutionContext();

        if (scenario.isFailed()) {
            executionContext.fail(
                    new RuntimeException("Scenario execution failed")
            );
        } else {
            executionContext.complete();
        }

        browserSessionManager.closeScenario(scenario.getId());
    }
    @AfterAll
    public static void afterAllScenarios() {
        BrowserSessionManagerHolder.closeAll();
    }
}