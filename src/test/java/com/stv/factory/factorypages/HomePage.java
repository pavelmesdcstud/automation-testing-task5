package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waiters;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends Page {
  private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

  @FindBy(xpath = "//a[contains(@class, 'btn-primary') and @href='#booking']")
  private WebElement bookNowButton;

  @FindBy(id = "booking")
  private WebElement bookingSection;

  public boolean isPageDisplayed() {
    Waiters.waitForElementVisible(getDriver(), DEFAULT_WAIT, bookNowButton);
    return bookNowButton.isDisplayed();
  }

  public void clickBook() {
    new WebDriverWait(getDriver(), DEFAULT_WAIT)
        .until(ExpectedConditions.elementToBeClickable(bookNowButton))
        .click();
  }

  public boolean isBookingSectionDisplayed() {
    Waiters.waitForElementVisible(getDriver(), DEFAULT_WAIT, bookingSection);
    return bookingSection.isDisplayed();
  }

}
