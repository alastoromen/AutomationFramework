package com.medaina.automation.core.browser;

import com.medaina.automation.core.config.BrowserConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BrowserInitializerTest {

    @Test
    void shouldRejectNullBrowserConfig() {
        BrowserInitializer initializer = new BrowserInitializer();

        assertThrows(
                NullPointerException.class,
                () -> initializer.initialize(null)
        );
    }
}