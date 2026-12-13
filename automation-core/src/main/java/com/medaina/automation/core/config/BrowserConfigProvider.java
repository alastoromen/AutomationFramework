package com.medaina.automation.core.config;

import java.util.Locale;

public final class BrowserConfigProvider {

    public BrowserConfig getConfig() {
        String browserName = System.getProperty(
                "automation.browser",
                "chrome"
        );

        boolean headless = Boolean.parseBoolean(
                System.getProperty("automation.headless", "false")
        );

        String sessionMode = System.getProperty(
                "automation.session.mode",
                "isolated"
        );

        BrowserSessionMode mode = BrowserSessionMode.valueOf(
                sessionMode.toUpperCase(Locale.ROOT)
        );

        return new BrowserConfig(browserName, headless, mode);
    }
}