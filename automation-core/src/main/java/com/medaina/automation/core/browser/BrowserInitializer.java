package com.medaina.automation.core.browser;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.spi.Browser;
import com.medaina.automation.core.spi.BrowserFactory;
import com.medaina.automation.core.spi.BrowserFactoryProvider;

import java.util.Objects;

public final class BrowserInitializer {

    private final BrowserFactoryProvider factoryProvider;

    public BrowserInitializer() {
        this.factoryProvider = new BrowserFactoryProvider();
    }

    public Browser initialize(BrowserConfig config) {
        Objects.requireNonNull(config, "Browser config cannot be null");

        BrowserFactory factory = factoryProvider.getFactory(config);
        Browser browser = factory.create(config);
        browser.start();

        return browser;
    }
}