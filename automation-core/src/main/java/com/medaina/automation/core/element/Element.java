package com.medaina.automation.core.element;

public interface Element {

    void click();

    void type(String text);

    void clear();

    String getText();
    String getAttribute(String name);
    void selectByVisibleText(String text);

}