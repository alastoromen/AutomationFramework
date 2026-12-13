package com.medaina.automation.selenium;

import com.medaina.automation.core.config.BrowserConfig;
import com.medaina.automation.core.spi.Browser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import com.medaina.automation.core.element.*;
import org.openqa.selenium.By;

import java.util.Objects;

public final class SeleniumBrowser implements Browser {
    private final BrowserConfig config;
    private WebDriver driver;

    public SeleniumBrowser(BrowserConfig config) {
        this.config = Objects.requireNonNull(config, "Browser config cannot be null");
    }

    @Override
    public void start() {
        if (driver != null) {
            throw new IllegalStateException("Browser is already started");
        }

        if (!"chrome".equals(config.getBrowserName())) {
            throw new IllegalArgumentException(
                    "Unsupported browser: " + config.getBrowserName()
            );
        }

        ChromeOptions options = new ChromeOptions();

        if (config.isHeadless()) {
            options.addArguments("--headless=new");
        }

        driver = new ChromeDriver(options);

        options.addArguments("--window-size=1920,1080");
    }

    @Override
    public void navigateTo(String url) {
        if (driver == null) {
            throw new IllegalStateException("Browser has not been started");
        }

        Objects.requireNonNull(url, "URL cannot be null");

        if (url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be blank");
        }

        driver.get(url);
    }
    @Override
    public String getCurrentUrl() {
        if (driver == null) {
            throw new IllegalStateException("Browser has not been started");
        }

        return driver.getCurrentUrl();
    }

    @Override
    public void close() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
    @Override
    public Element findElement(ElementLocator locator) {
        Objects.requireNonNull(locator, "Element locator cannot be null");

        if (driver == null) {
            throw new IllegalStateException("Browser has not been started");
        }

        By by = switch (locator.getStrategy()) {
            case ID -> By.id(locator.getValue());
            case NAME -> By.name(locator.getValue());
            case CLASS_NAME -> By.className(locator.getValue());
            case CSS_SELECTOR -> By.cssSelector(locator.getValue());
            case XPATH -> By.xpath(locator.getValue());
            case TAG_NAME -> By.tagName(locator.getValue());
            case LINK_TEXT -> By.linkText(locator.getValue());
            case PARTIAL_LINK_TEXT -> By.partialLinkText(locator.getValue());
        };

        return new SeleniumElement(driver.findElement(by));
    }
}