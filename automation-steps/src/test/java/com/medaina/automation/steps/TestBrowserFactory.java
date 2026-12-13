package com.medaina.automation.steps;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.element.*;
import com.medaina.automation.core.spi.Browser;
import com.medaina.automation.core.spi.BrowserFactory;

public final class TestBrowserFactory implements BrowserFactory {

    @Override
    public boolean supports(BrowserConfig config) {
        return true;
    }

    @Override
    public Browser create(BrowserConfig config) {
        return new TestBrowser();
    }

    private static final class TestBrowser implements Browser {

        @Override
        public void start() {
        }

        @Override
        public void navigateTo(String url) {
        }

        @Override
        public void close() {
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