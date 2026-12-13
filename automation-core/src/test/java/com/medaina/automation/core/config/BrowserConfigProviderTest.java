package com.medaina.automation.core.config;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BrowserConfigProviderTest {

    private String originalBrowser;
    private String originalHeadless;
    private String originalSessionMode;

    private final BrowserConfigProvider provider = new BrowserConfigProvider();

    @BeforeEach
    void setUp() {
        originalBrowser = System.getProperty("automation.browser");
        originalHeadless = System.getProperty("automation.headless");
        originalSessionMode = System.getProperty("automation.session.mode");

        System.clearProperty("automation.browser");
        System.clearProperty("automation.headless");
        System.clearProperty("automation.session.mode");
    }

    @AfterEach
    void tearDown() {
        restoreProperty("automation.browser", originalBrowser);
        restoreProperty("automation.headless", originalHeadless);
        restoreProperty("automation.session.mode", originalSessionMode);
    }

    @Test
    void shouldReturnDefaultConfiguration() {
        BrowserConfig config = provider.getConfig();

        assertEquals("chrome", config.getBrowserName());
        assertFalse(config.isHeadless());
        assertEquals(BrowserSessionMode.ISOLATED, config.getSessionMode());
    }

    @Test
    void shouldLoadCustomConfiguration() {
        System.setProperty("automation.browser", "firefox");
        System.setProperty("automation.headless", "true");
        System.setProperty("automation.session.mode", "persistent");

        BrowserConfig config = provider.getConfig();

        assertEquals("firefox", config.getBrowserName());
        assertTrue(config.isHeadless());
        assertEquals(BrowserSessionMode.PERSISTENT, config.getSessionMode());
    }

    @Test
    void shouldNormalizeSessionModeCase() {
        System.setProperty("automation.session.mode", "Persistent");

        BrowserConfig config = provider.getConfig();

        assertEquals(BrowserSessionMode.PERSISTENT, config.getSessionMode());
    }

    private void restoreProperty(String key, String value) {
        if (value == null) {
            System.clearProperty(key);
        } else {
            System.setProperty(key, value);
        }
    }
}