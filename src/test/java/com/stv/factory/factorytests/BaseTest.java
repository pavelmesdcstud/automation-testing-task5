package com.stv.factory.factorytests;

import com.stv.framework.core.drivers.MyDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

import static com.stv.framework.core.lib.ImmotionPageURLs.START_URL;

public class BaseTest {

    protected static final String ADMIN_URL = START_URL + "/admin";
    protected static final String ADMIN_ROOMS_URL = START_URL + "/admin/rooms";

    public static WebDriver getDriver() {
        return MyDriver.getDriver();
    }

    @BeforeClass(description = "Start browser")
    public void setUpClass() {
        WebDriver driver = getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }

    @BeforeMethod(description = "Open admin login page")
    public void openAdminPage() {
        getDriver().get(ADMIN_URL);
    }

    @AfterMethod(description = "Reset browser state between tests")
    public void resetBrowserState() {
        WebDriver driver = getDriver();
        driver.manage().deleteAllCookies();
        if (driver instanceof JavascriptExecutor js) {
            js.executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        }
    }

    @AfterClass(description = "Close browser")
    public void tearDownClass() {
        MyDriver.quitDriver();
    }
}
