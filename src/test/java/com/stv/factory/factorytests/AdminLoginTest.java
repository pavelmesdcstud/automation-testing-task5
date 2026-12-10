package com.stv.factory.factorytests;

import com.stv.factory.factorypages.AdminLoginPage;
import com.stv.factory.factorypages.AdminRoomsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminLoginTest extends BaseTest {

    @Test(description = "TC-1: Login works with valid credentials")
    public void testLoginWithValidCredentials() {
        AdminRoomsPage roomsPage = new AdminLoginPage()
                .enterUsername("admin")
                .enterPassword("password")
                .clickLoginExpectingRoomsPage();

        Assert.assertEquals(
                roomsPage.getCurrentUrl(),
                ADMIN_ROOMS_URL,
                "Expected transition to the Rooms administration page"
        );
        Assert.assertTrue(
                roomsPage.isRoomsPageDisplayed(),
                "Expected Rooms administration page content to be visible"
        );
    }

    @Test(description = "TC-2: Login fails with incorrect credentials")
    public void testLoginFailsWithIncorrectCredentials() {
        AdminLoginPage loginPage = new AdminLoginPage()
                .enterUsername("nobody")
                .enterPassword("nothing")
                .clickLoginExpectingErrorAlert();

        Assert.assertEquals(
                loginPage.getCurrentUrl(),
                ADMIN_URL,
                "Expected browser to remain on the Admin login page after failed login"
        );
        Assert.assertTrue(
                loginPage.isErrorMessageDisplayed(),
                "Expected error alert to be visible"
        );
        Assert.assertEquals(
                loginPage.getErrorMessageText(),
                "Invalid credentials",
                "Expected 'Invalid credentials' error message"
        );
        Assert.assertTrue(
                loginPage.isErrorDisplayedAboveUsernameField(),
                "Expected error message to be displayed above the Username field"
        );
    }
}
