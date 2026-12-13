package com.medaina.automation.selenium;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.spi.BrowserFactory;
import com.medaina.automation.core.spi.BrowserFactoryProvider;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class BrowserFactoryProviderTest {

    @Test
    void shouldDiscoverSeleniumBrowserFactory() {
        BrowserFactoryProvider provider = new BrowserFactoryProvider();

        BrowserFactory factory = provider.getFactory(
                new BrowserConfig("chrome", true)
        );

        assertInstanceOf(SeleniumBrowserFactory.class, factory);
    }
    @Test
    void shouldSupportChromeBrowser() {
        SeleniumBrowserFactory factory = new SeleniumBrowserFactory();

        assertTrue(factory.supports(new BrowserConfig("chrome", true)));
    }
    @Test
    void shouldNotSupportFirefoxBrowser() {
        SeleniumBrowserFactory factory = new SeleniumBrowserFactory();

        assertFalse(factory.supports(new BrowserConfig("firefox", true)));
    }
    @Test
    void shouldThrowExceptionWhenNoFactorySupportsBrowser() {
        BrowserFactoryProvider provider = new BrowserFactoryProvider();

        assertThrows(
                IllegalArgumentException.class,
                () -> provider.getFactory(new BrowserConfig("firefox", true))
        );
    }
}