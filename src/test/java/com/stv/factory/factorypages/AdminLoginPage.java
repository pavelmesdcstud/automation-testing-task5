package com.stv.factory.factorypages;

import com.stv.framework.core.lib.ImmotionPageURLs;
import com.stv.framework.core.utils.Waiters;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminLoginPage extends Page {

  private static final Duration WAIT = Duration.ofSeconds(10);

  @FindBy(id = "username")
  private WebElement usernameInput;

  @FindBy(id = "password")
  private WebElement passwordInput;

  @FindBy(id = "doLogin")
  private WebElement loginButton;

  @FindBy(xpath = "//button[text()='Logout'] ")
  private WebElement logoutButton;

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

  public HomePage clickLogoutExpectingHomepage() {
    logoutButton.click();
    new WebDriverWait(getDriver(), WAIT).until(
        ExpectedConditions.urlToBe(ImmotionPageURLs.START_URL + "/"));
    return new HomePage();
  }

  public boolean isErrorMessageDisplayed() {
    return logoutButton.isDisplayed();
  }

  public String getErrorMessageText() {
    return logoutButton.getText().trim();
  }

  public boolean isErrorDisplayedAboveUsernameField() {
    return logoutButton.getLocation().getY() < usernameInput.getLocation().getY();
  }
}
