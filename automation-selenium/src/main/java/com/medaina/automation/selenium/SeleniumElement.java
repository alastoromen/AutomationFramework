package com.medaina.automation.selenium;

import com.medaina.automation.core.element.Element;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import java.util.Objects;

public final class SeleniumElement implements Element {

    private final WebElement webElement;

    public SeleniumElement(WebElement webElement) {
        this.webElement = Objects.requireNonNull(
                webElement,
                "Web element cannot be null"
        );
    }

    @Override
    public void click() {
        /*System.out.println("SeleniumElement.click() reached");
        System.out.println("Element location: " + webElement.getLocation());
        System.out.println("Element size: " + webElement.getSize());

        JavascriptExecutor js = (JavascriptExecutor) ((WrapsDriver) webElement).getWrappedDriver();
        System.out.println(
                "Viewport: " + js.executeScript(
                        "return {width: window.innerWidth, height: window.innerHeight, " +
                                "scrollY: window.scrollY, scrollX: window.scrollX}"
                )
        );*/

        webElement.click();
    }

    @Override
    public void type(String text) {
        Objects.requireNonNull(text, "Text cannot be null");
        webElement.sendKeys(text);
    }

    @Override
    public void clear() {
        webElement.clear();
    }

    @Override
    public String getText() {
        return webElement.getText();
    }
    @Override
    public String getAttribute(String name) {
        Objects.requireNonNull(name, "Attribute name cannot be null");
        return webElement.getAttribute(name);
    }
    @Override
    public void selectByVisibleText(String text) {
        Objects.requireNonNull(text, "Text cannot be null");
        new Select(webElement).selectByVisibleText(text);
    }

}