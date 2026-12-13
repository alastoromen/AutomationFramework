package com.medaina.automation.core.browser;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.config.BrowserSessionMode;
import com.medaina.automation.core.spi.Browser;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class BrowserSessionManager {

    private final Function<BrowserConfig, Browser> browserCreator;
    private final Map<String, Browser> isolatedBrowsers = new ConcurrentHashMap<>();

    private Browser persistentBrowser;
    private BrowserConfig persistentConfig;


    public BrowserSessionManager(Function<BrowserConfig, Browser> browserCreator) {
        this.browserCreator = Objects.requireNonNull(
                browserCreator,
                "Browser creator cannot be null"
        );
    }

    public BrowserSessionManager() {
        this.browserCreator = config ->
                new BrowserInitializer().initialize(config);
    }

    public synchronized Browser getBrowser(
            String scenarioId,
            BrowserConfig config
    ) {
        Objects.requireNonNull(scenarioId, "Scenario ID cannot be null");
        Objects.requireNonNull(config, "Browser config cannot be null");

        if (scenarioId.isBlank()) {
            throw new IllegalArgumentException("Scenario ID cannot be blank");
        }

        if (config.getSessionMode() == BrowserSessionMode.PERSISTENT) {
            return getPersistentBrowser(config);
        }

        return isolatedBrowsers.computeIfAbsent(
                scenarioId,
                id -> browserCreator.apply(config)
        );
    }

    private Browser getPersistentBrowser(BrowserConfig config) {
        if (persistentBrowser == null) {
            persistentBrowser = browserCreator.apply(config);
            persistentConfig = config;
        } else if (!persistentConfig.getBrowserName().equals(config.getBrowserName())
                || persistentConfig.isHeadless() != config.isHeadless()) {
            throw new IllegalStateException(
                    "Persistent browser configuration cannot change during execution"
            );
        }

        return persistentBrowser;
    }

    public void closeScenario(String scenarioId) {
        Browser browser = isolatedBrowsers.remove(scenarioId);

        if (browser != null) {
            browser.close();
        }
    }

    public synchronized void closeAll() {
        isolatedBrowsers.values().forEach(Browser::close);
        isolatedBrowsers.clear();

        if (persistentBrowser != null) {
            persistentBrowser.close();
            persistentBrowser = null;
            persistentConfig = null;
        }
    }
}