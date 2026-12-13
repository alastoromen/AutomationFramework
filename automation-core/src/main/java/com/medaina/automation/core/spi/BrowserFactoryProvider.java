package com.medaina.automation.core.spi;

import com.medaina.automation.core.config.BrowserConfig;

import java.util.Objects;
import java.util.ServiceLoader;

public final class BrowserFactoryProvider {

    public BrowserFactory getFactory(BrowserConfig config) {
        Objects.requireNonNull(config, "Browser config cannot be null");
        for (BrowserFactory factory : ServiceLoader.load(BrowserFactory.class)) {
            if (factory.supports(config)) {
                return factory;
            }
        }

        throw new IllegalArgumentException(
                "No browser factory found for: " + config.getBrowserName()
        );
    }
}