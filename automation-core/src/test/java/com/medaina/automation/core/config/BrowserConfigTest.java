package com.medaina.automation.core.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class BrowserConfigTest {

    @Test
    void shouldNormalizeBrowserName() {
        BrowserConfig config = new BrowserConfig("CHROME", false);

        assertEquals("chrome", config.getBrowserName());
    }
    @Test
    void shouldRejectBlankBrowserName() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BrowserConfig(" ", false)
        );
    }
    @Test
    void shouldRejectNullBrowserName() {
        assertThrows(
                NullPointerException.class,
                () -> new BrowserConfig(null, false)
        );
    }
    @Test
    void shouldDefaultToIsolatedSessionMode() {
        BrowserConfig config = new BrowserConfig("chrome", true);

        assertEquals(BrowserSessionMode.ISOLATED, config.getSessionMode());
    }

    @Test
    void shouldAcceptPersistentSessionMode() {
        BrowserConfig config = new BrowserConfig(
                "chrome",
                true,
                BrowserSessionMode.PERSISTENT
        );

        assertEquals(BrowserSessionMode.PERSISTENT, config.getSessionMode());
    }
}
