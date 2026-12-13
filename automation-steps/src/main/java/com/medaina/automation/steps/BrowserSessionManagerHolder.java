package com.medaina.automation.steps;

import com.medaina.automation.core.browser.BrowserSessionManager;

public final class BrowserSessionManagerHolder {

    private static final BrowserSessionManager INSTANCE =
            new BrowserSessionManager();

    private BrowserSessionManagerHolder() {
    }

    public static BrowserSessionManager getInstance() {
        return INSTANCE;
    }

    public static void closeAll() {
        INSTANCE.closeAll();
    }
}