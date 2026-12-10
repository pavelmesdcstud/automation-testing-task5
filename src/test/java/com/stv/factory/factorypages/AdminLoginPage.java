package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminLoginPage extends Page {

    private static final Duration WAIT = Duration.ofSeconds(10);

    @FindBy(id = "username")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "doLogin")
    private WebElement loginButton;

    @FindBy(css = ".alert.alert-danger")
    private WebElement errorAlert;

    public AdminLoginPage enterUsername(String username) {
        Waiters.waitForElementVisible(getDriver(), WAIT, usernameInput);
        usernameInput.clear();
        usernameInput.sendKeys(username);
        return this;
    }

    public AdminLoginPage enterPassword(String password) {
        Waiters.waitForElementVisible(getDriver(), WAIT, passwordInput);
        passwordInput.clear();
        passwordInput.sendKeys(password);
        return this;
    }

    public AdminRoomsPage clickLoginExpectingRoomsPage() {
        loginButton.click();
        new WebDriverWait(getDriver(), WAIT)
                .until(ExpectedConditions.urlContains("/admin/rooms"));
        return new AdminRoomsPage();
    }

    public AdminLoginPage clickLoginExpectingErrorAlert() {
        loginButton.click();
        Waiters.waitForElementVisible(getDriver(), WAIT, errorAlert);
        return this;
    }

    public boolean isErrorMessageDisplayed() {
        return errorAlert.isDisplayed();
    }

    public String getErrorMessageText() {
        return errorAlert.getText().trim();
    }

    public boolean isErrorDisplayedAboveUsernameField() {
        return errorAlert.getLocation().getY() < usernameInput.getLocation().getY();
    }
}
