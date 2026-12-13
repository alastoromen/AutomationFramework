package com.medaina.automation.steps;

import com.medaina.automation.core.command.CommandExecutor;
import com.medaina.automation.core.context.*;
import com.medaina.automation.core.element.*;
import com.medaina.automation.core.spi.Browser;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CommonStepsTest {

    @Test
    void shouldShareScenarioStateAcrossSteps() {
        ScenarioContextProvider provider = createProvider();

        CommandExecutor executor = new CommandExecutor();

        CommonSteps firstSteps = new CommonSteps(provider, executor);
        CommonSteps secondSteps = new CommonSteps(provider, executor);

        firstSteps.storeValue("admin", "username");
        secondSteps.retrieveValue("username");
        secondSteps.verifyRetrievedValue("admin");
    }

    @Test
    void shouldNavigateUsingScenarioBrowser() {
        ScenarioContextProvider provider = createProvider();
        FakeBrowser browser = new FakeBrowser();

        provider.get()
                .getScenarioState()
                .set("browser", browser);

        CommonSteps steps = new CommonSteps(
                provider,
                new CommandExecutor()
        );

        steps.navigateTo("https://example.com");

        assertEquals("https://example.com", browser.getLastUrl());
    }

    private ScenarioContextProvider createProvider() {
        ExecutionContext executionContext = new ExecutionContext();
        executionContext.initialize();
        executionContext.start();

        ScenarioContext scenarioContext = new ScenarioContext(
                "test-id",
                "Test scenario",
                "test.feature",
                Set.of(),
                executionContext
        );

        ScenarioContextProvider provider = new ScenarioContextProvider();
        provider.initialize(scenarioContext);

        return provider;
    }

    private static class FakeBrowser implements Browser {

        private String lastUrl;

        @Override
        public void start() {
        }

        @Override
        public void navigateTo(String url) {
            this.lastUrl = url;
        }

        @Override
        public void close() {
        }

        String getLastUrl() {
            return lastUrl;
        }
        @Override
        public String getCurrentUrl() {
            return "https://example.com";
        }
        @Override
        public Element findElement(ElementLocator locator) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }
}