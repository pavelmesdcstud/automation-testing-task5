package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waiters;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Page {
  private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

  @FindBy(xpath = "//a[contains(@class, 'btn-primary') and @href='#booking']")
  private WebElement bookNowButton;

  public boolean isPageDisplayed() {
    Waiters.waitForElementVisible(getDriver(), DEFAULT_WAIT, bookNowButton);
    return bookNowButton.isDisplayed();
  }

}
