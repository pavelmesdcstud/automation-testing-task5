package com.stv.factory.factorypages;

import com.stv.framework.core.drivers.MyDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public abstract class Page {

    protected Page() {
        PageFactory.initElements(getDriver(), this);
    }

    protected static WebDriver getDriver() {
        return MyDriver.getDriver();
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }
}
