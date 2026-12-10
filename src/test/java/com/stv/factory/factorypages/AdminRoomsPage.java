package com.stv.factory.factorypages;

import com.stv.framework.core.utils.Waiters;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

public class AdminRoomsPage extends Page {

    private static final Duration DEFAULT_WAIT = Duration.ofSeconds(10);

    @FindBy(id = "createRoom")
    private WebElement createRoomButton;

    public boolean isRoomsPageDisplayed() {
        Waiters.waitForElementVisible(getDriver(), DEFAULT_WAIT, createRoomButton);
        return createRoomButton.isDisplayed();
    }
}
