package com.medaina.automation.core.spi;
import com.medaina.automation.core.element.Element;
import com.medaina.automation.core.element.ElementLocator;

public interface Browser {

    void start();

    void navigateTo(String url);

    String getCurrentUrl();

    void close();
    Element findElement(ElementLocator locator);
}