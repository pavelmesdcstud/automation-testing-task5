package com.stv.design.designpages;

import com.stv.framework.core.utils.Waiters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.time.Duration;

/* Created by tatti on 5/25/2024*/
public class MainPage extends Page {
    private final By BRAND_LOGO = By.className("navbar-brand");
    private final By ADMIN_NAVIGATION_LINK =By.xpath("//a[contains(text(), 'Admin')][@class='nav-link']//parent::li");

    public boolean isMainLogoDisplayed() {
        WebElement registerLink = getDriver().findElement(BRAND_LOGO);
        return registerLink.isDisplayed();
    }

    public MainPage clickOnAdminNavigationLink() throws InterruptedException {
        WebElement adminPanel = getDriver().findElement(ADMIN_NAVIGATION_LINK);
        Waiters.waitForElementVisible(getDriver(), Duration.ofSeconds(4), adminPanel);
        adminPanel.click();
        return this;
    }

}
