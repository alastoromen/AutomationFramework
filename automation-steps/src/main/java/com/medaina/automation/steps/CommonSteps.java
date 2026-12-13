package com.medaina.automation.steps;

import com.medaina.automation.core.command.CommandExecutor;
import com.medaina.automation.core.context.ScenarioContext;
import com.medaina.automation.core.element.*;
import com.medaina.automation.core.spi.Browser;
import io.cucumber.java.en.When;

public class CommonSteps {

    private static final String BROWSER_STATE_KEY = "browser";

    private final ScenarioContextProvider contextProvider;
    private final CommandExecutor commandExecutor;

    public CommonSteps(
            ScenarioContextProvider contextProvider,
            CommandExecutor commandExecutor
    ) {
        this.contextProvider = contextProvider;
        this.commandExecutor = commandExecutor;
    }

    @When("I wait for {int} seconds")
    public void waitForSeconds(int seconds) {
        commandExecutor.execute(
                "Wait",
                contextProvider.get().getExecutionContext(),
                () -> {
                    if (seconds < 1) {
                        throw new IllegalArgumentException(
                                "Wait duration must be greater than zero"
                        );
                    }

                    try {
                        Thread.sleep(seconds * 1000L);
                    } catch (InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException(
                                "Wait execution was interrupted",
                                exception
                        );
                    }
                }
        );
    }

    @When("I store {string} as {string}")
    public void storeValue(String value, String key) {
        commandExecutor.execute(
                "Store",
                contextProvider.get().getExecutionContext(),
                () -> contextProvider.get()
                        .getScenarioState()
                        .set(key, value)
        );
    }

    @When("I retrieve the value stored as {string}")
    public void retrieveValue(String key) {
        Object value = contextProvider.get()
                .getScenarioState()
                .get(key);

        if (value == null) {
            throw new IllegalStateException("No value found for key: " + key);
        }

        contextProvider.get()
                .getScenarioState()
                .set("lastRetrievedValue", value);
    }

    @When("I verify the retrieved value is {string}")
    public void verifyRetrievedValue(String expectedValue) {
        commandExecutor.execute(
                "Verify",
                contextProvider.get().getExecutionContext(),
                () -> {
                    Object actualValue = contextProvider.get()
                            .getScenarioState()
                            .get("lastRetrievedValue");

                    if (!expectedValue.equals(actualValue)) {
                        throw new AssertionError(
                                "Retrieved value does not match expected value"
                        );
                    }
                }
        );
    }

    @When("I navigate to {string}")
    public void navigateTo(String url) {
        commandExecutor.execute(
                "Navigate",
                contextProvider.get().getExecutionContext(),
                () -> getBrowser().navigateTo(url)
        );
    }

    private Browser getBrowser() {
        ScenarioContext scenarioContext = contextProvider.get();

        Object browser = scenarioContext.getScenarioState()
                .get(BROWSER_STATE_KEY);

        if (!(browser instanceof Browser)) {
            throw new IllegalStateException(
                    "No browser is available for the current scenario"
            );
        }

        return (Browser) browser;
    }
    @When("I verify the current URL is {string}")
    public void verifyCurrentUrl(String expectedUrl) {
        commandExecutor.execute(
                "Verify URL",
                contextProvider.get().getExecutionContext(),
                () -> {
                    String actualUrl = getBrowser().getCurrentUrl();

                    if (!expectedUrl.equals(actualUrl)) {
                        throw new AssertionError(
                                "Expected URL: " + expectedUrl
                                        + ", but was: " + actualUrl
                        );
                    }
                }
        );
    }
    @When("I type {string} into the element located by {string} using {string}")
    public void typeIntoElement(String text, String value, String strategy) {
        Browser browser = getBrowser();

        LocatorStrategy locatorStrategy = LocatorStrategy.valueOf(
                strategy.toUpperCase()
        );

        browser.findElement(new ElementLocator(locatorStrategy, value))
                .type(text);
    }
    @When("I click the element located by {string} using {string}")
    public void clickElement(String value, String strategy) {
        Browser browser = getBrowser();

        LocatorStrategy locatorStrategy = LocatorStrategy.valueOf(
                strategy.toUpperCase()
        );

        browser.findElement(new ElementLocator(locatorStrategy, value))
                .click();
    }
    @When("I verify the element located by {string} using {string} contains text {string}")
    public void verifyElementText(String value, String strategy, String expectedText) {
        Browser browser = getBrowser();

        LocatorStrategy locatorStrategy = LocatorStrategy.valueOf(
                strategy.toUpperCase()
        );

        String actualText = browser.findElement(
                new ElementLocator(locatorStrategy, value)
        ).getAttribute("value");

        if (!actualText.contains(expectedText)) {
            throw new AssertionError(
                    "Expected element text to contain '%s' but was '%s'"
                            .formatted(expectedText, actualText)
            );
        }
    }
    @When("I clear the element located by {string} using {string}")
    public void clearElement(String value, String strategy) {
        Browser browser = getBrowser();

        LocatorStrategy locatorStrategy = LocatorStrategy.valueOf(
                strategy.toUpperCase()
        );

        browser.findElement(new ElementLocator(locatorStrategy, value))
                .clear();
    }
}