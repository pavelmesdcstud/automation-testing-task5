package com.stv.framework.core.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class MyDriver {
    private static WebDriver driver;

    private MyDriver() {

    }

    public static WebDriver getDriver() {

        if (driver == null) {
            setChromeDriver();
//            setFireFox();
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }

    private static void setChromeDriver() {
        driver = new ChromeDriver();
    }

    /**
     * The method can be used to run tests in Fire fox
     */
    private static void setFireFox() {
        driver = new FirefoxDriver();
    }
}
