package com.medaina.automation.core.config;

import java.util.Locale;
import java.util.Objects;

public final class BrowserConfig {

    private final String browserName;
    private final boolean headless;
    private final BrowserSessionMode sessionMode;

    public BrowserConfig(String browserName, boolean headless) {
        this(browserName, headless, BrowserSessionMode.ISOLATED);
    }

    public BrowserConfig(String browserName, boolean headless, BrowserSessionMode sessionMode) {
        Objects.requireNonNull(browserName, "Browser name cannot be null");
        Objects.requireNonNull(sessionMode, "Session mode cannot be null");

        if (browserName.isBlank()) {
            throw new IllegalArgumentException("Browser name cannot be blank");
        }

        this.browserName = browserName;
        this.headless = headless;
        this.sessionMode = sessionMode;
    }

    public String getBrowserName() {
        return browserName.toLowerCase(Locale.ROOT);
    }

    public boolean isHeadless() {
        return headless;
    }

    public BrowserSessionMode getSessionMode() {
        return sessionMode;
    }
}