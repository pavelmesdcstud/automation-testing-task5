package com.stv.factory.factorytests;

import com.stv.factory.factorypages.AdminLoginPage;
import com.stv.factory.factorypages.AdminRoomsPage;
import com.stv.factory.factorypages.HomePage;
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

    @Test(description = "TC-2: Logout button transitions browser to homepage")
    public void testLogoutButtonTransitionToHomepage() {
        HomePage homePage = new AdminLoginPage()
                .clickLogoutExpectingHomepage();

        Assert.assertTrue(
                homePage.isPageDisplayed(),
                "Expected browser to display homepage"
        );
    }
}
