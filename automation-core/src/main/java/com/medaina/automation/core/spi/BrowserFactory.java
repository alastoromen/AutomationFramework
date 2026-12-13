package com.medaina.automation.core.spi;

import com.medaina.automation.core.config.BrowserConfig;

public interface BrowserFactory {

    boolean supports(BrowserConfig config);

    Browser create(BrowserConfig config);

}