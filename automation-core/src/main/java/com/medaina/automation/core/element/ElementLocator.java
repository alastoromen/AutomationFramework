package com.medaina.automation.core.element;

import java.util.Objects;

public final class ElementLocator {

    private final LocatorStrategy strategy;
    private final String value;

    public ElementLocator(LocatorStrategy strategy, String value) {
        this.strategy = Objects.requireNonNull(
                strategy,
                "Locator strategy cannot be null"
        );

        Objects.requireNonNull(value, "Locator value cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(
                    "Locator value cannot be blank"
            );
        }

        this.value = value;
    }

    public LocatorStrategy getStrategy() {
        return strategy;
    }

    public String getValue() {
        return value;
    }
}