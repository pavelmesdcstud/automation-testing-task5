package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waiters;
import java.time.Duration;
import java.time.LocalDate;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

  @FindBy(xpath = "(//*[@id='booking']//input)[1]")
  private WebElement checkInInput;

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

  public boolean isPastCheckInDateSelectable() {
    LocalDate yesterday = LocalDate.now().minusDays(1);
    boolean isYesterdayPreviousMonth = yesterday.getMonthValue() != LocalDate.now().getMonthValue();
    var expectedDayClass = "react-datepicker__day--0%Td".formatted(yesterday);
    Waiters.waitForElementVisible(getDriver(), DEFAULT_WAIT, checkInInput);
    scrollIntoCenter(checkInInput);
    clickElement(checkInInput);
    new WebDriverWait(getDriver(), DEFAULT_WAIT)
        .until(
            ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".react-datepicker__day--today")));
    for (WebElement day : getDriver().findElements(By.cssSelector(".react-datepicker__day"))) {
      String classes = day.getAttribute("class");
      if (classes == null
          || !classes.contains(expectedDayClass)
          || (isYesterdayPreviousMonth
              && !classes.contains("react-datepicker__day--outside-month"))) {
        continue;
      }
      boolean enabled = !classes.contains("react-datepicker__day--disabled");
      if (enabled) {
        clickElement(day);
      }
      return enabled;
    }
    return false;
  }

  public String getCheckInInputValue() {
    new WebDriverWait(getDriver(), DEFAULT_WAIT)
        .until(ExpectedConditions.visibilityOf(checkInInput));
    String value = checkInInput.getAttribute("value");
    return value == null ? "" : value.trim();
  }

  private WebElement footerQuickLink(String linkText) {
    By by = By.xpath("//footer//a[normalize-space()='" + linkText + "']");
    new WebDriverWait(getDriver(), DEFAULT_WAIT)
        .until(ExpectedConditions.presenceOfElementLocated(by));
    return getDriver().findElement(by);
  }

  private void scrollIntoCenter(WebElement element) {
        ((JavascriptExecutor) getDriver()).executeScript(
            "arguments[0].scrollIntoView({block: 'center'});", element);
  }

  private void clickElement(WebElement element) {
      new WebDriverWait(getDriver(), DEFAULT_WAIT)
          .until(ExpectedConditions.elementToBeClickable(element))
          .click();
  }

  public void clickFooterQuickLink(String linkText) {
    WebElement link = footerQuickLink(linkText);
    scrollIntoCenter(link);
    clickElement(link);
  }
}
