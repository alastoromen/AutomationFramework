package com.medaina.automation.core.browser;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.config.BrowserSessionMode;
import com.medaina.automation.core.element.Element;
import com.medaina.automation.core.element.ElementLocator;
import com.medaina.automation.core.spi.Browser;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BrowserSessionManagerTest {

    @Test
    void shouldCreateSeparateBrowsersForIsolatedScenarios() {
        List<FakeBrowser> browsers = new ArrayList<>();

        BrowserSessionManager manager = new BrowserSessionManager(config -> {
            FakeBrowser browser = new FakeBrowser();
            browsers.add(browser);
            return browser;
        });

        BrowserConfig config = new BrowserConfig("chrome", true);

        Browser first = manager.getBrowser("scenario-1", config);
        Browser second = manager.getBrowser("scenario-2", config);

        assertNotSame(first, second);
        assertEquals(2, browsers.size());
    }

    @Test
    void shouldReuseBrowserWithinSameIsolatedScenario() {
        List<FakeBrowser> browsers = new ArrayList<>();

        BrowserSessionManager manager = new BrowserSessionManager(config -> {
            FakeBrowser browser = new FakeBrowser();
            browsers.add(browser);
            return browser;
        });

        BrowserConfig config = new BrowserConfig("chrome", true);

        Browser first = manager.getBrowser("scenario-1", config);
        Browser second = manager.getBrowser("scenario-1", config);

        assertSame(first, second);
        assertEquals(1, browsers.size());
    }

    @Test
    void shouldReusePersistentBrowserAcrossScenarios() {
        List<FakeBrowser> browsers = new ArrayList<>();

        BrowserSessionManager manager = new BrowserSessionManager(config -> {
            FakeBrowser browser = new FakeBrowser();
            browsers.add(browser);
            return browser;
        });

        BrowserConfig config = new BrowserConfig(
                "chrome",
                true,
                BrowserSessionMode.PERSISTENT
        );

        Browser first = manager.getBrowser("scenario-1", config);
        Browser second = manager.getBrowser("scenario-2", config);

        assertSame(first, second);
        assertEquals(1, browsers.size());
    }

    @Test
    void shouldCloseIsolatedBrowserWhenScenarioEnds() {
        FakeBrowser browser = new FakeBrowser();

        BrowserSessionManager manager = new BrowserSessionManager(config -> browser);

        manager.getBrowser(
                "scenario-1",
                new BrowserConfig("chrome", true)
        );

        manager.closeScenario("scenario-1");

        assertTrue(browser.isClosed());
    }

    @Test
    void shouldCloseAllBrowsers() {
        List<FakeBrowser> browsers = new ArrayList<>();

        BrowserSessionManager manager = new BrowserSessionManager(config -> {
            FakeBrowser browser = new FakeBrowser();
            browsers.add(browser);
            return browser;
        });

        manager.getBrowser(
                "scenario-1",
                new BrowserConfig("chrome", true)
        );

        manager.getBrowser(
                "scenario-2",
                new BrowserConfig("chrome", true, BrowserSessionMode.PERSISTENT)
        );

        manager.closeAll();

        assertEquals(2, browsers.size());
        assertTrue(browsers.stream().allMatch(FakeBrowser::isClosed));
    }

    @Test
    void shouldRejectDifferentPersistentConfigurations() {
        BrowserSessionManager manager = new BrowserSessionManager(
                config -> new FakeBrowser()
        );

        manager.getBrowser(
                "scenario-1",
                new BrowserConfig("chrome", true, BrowserSessionMode.PERSISTENT)
        );

        assertThrows(
                IllegalStateException.class,
                () -> manager.getBrowser(
                        "scenario-2",
                        new BrowserConfig("chrome", false, BrowserSessionMode.PERSISTENT)
                )
        );
    }
    @Test
    void shouldRejectBlankScenarioId() {
        BrowserSessionManager manager = new BrowserSessionManager(
                config -> new FakeBrowser()
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> manager.getBrowser(
                        " ",
                        new BrowserConfig("chrome", true)
                )
        );
    }
    @Test
    void shouldRejectNullBrowserCreator() {
        assertThrows(
                NullPointerException.class,
                () -> new BrowserSessionManager(null)
        );
    }

    private static class FakeBrowser implements Browser {

        private boolean closed;

        @Override
        public void start() {
        }

        @Override
        public void navigateTo(String url) {
        }

        @Override
        public void close() {
            closed = true;
        }

        boolean isClosed() {
            return closed;
        }
        @Override
        public String getCurrentUrl() {
            return "https://example.com";
        }
        @Override
        public Element findElement(ElementLocator locator) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

}