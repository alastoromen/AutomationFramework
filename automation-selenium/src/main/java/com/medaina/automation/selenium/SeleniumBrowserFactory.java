package com.medaina.automation.selenium;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.spi.Browser;
import com.medaina.automation.core.spi.BrowserFactory;

public final class SeleniumBrowserFactory implements BrowserFactory {

    @Override
    public Browser create(BrowserConfig config) {
        return new SeleniumBrowser(config);
    }
    @Override
    public boolean supports(BrowserConfig config) {
        return "chrome".equals(config.getBrowserName());
    }
}