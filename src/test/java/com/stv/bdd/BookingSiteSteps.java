package com.stv.bdd;

import com.stv.factory.factorypages.AdminLoginPage;
import com.stv.factory.factorypages.AdminRoomsPage;
import com.stv.factory.factorypages.HomePage;
import com.stv.framework.core.drivers.MyDriver;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import static com.stv.framework.core.lib.ImmotionPageURLs.START_URL;

public class BookingSiteSteps {
    private AdminLoginPage loginPage;
    private AdminRoomsPage roomsPage;
    private HomePage homePage;

    @Given("I am on the admin login page")
    public void openAdminLoginPage() {
        MyDriver.getDriver().get(START_URL + "/admin");
        loginPage = new AdminLoginPage();
    }

    @When("I log in with username {string} and password {string}")
    public void logIn(String username, String password) {
        roomsPage = loginPage.enterUsername(username)
                .enterPassword(password)
                .clickLoginExpectingRoomsPage();
    }

    @Then("I should see the Rooms administration page")
    public void verifyRoomsPage() {
        Assert.assertEquals(roomsPage.getCurrentUrl(), START_URL + "/admin/rooms",
                "Expected transition to the Rooms administration page");
        Assert.assertTrue(roomsPage.isRoomsPageDisplayed(),
                "Expected Rooms administration page content to be visible");
    }

    @Given("I am on the hotel homepage")
    public void openHomepage() {
        MyDriver.getDriver().get(START_URL);
        homePage = new HomePage();
    }

    @When("I select Book now")
    public void selectBookNow() {
        homePage.clickBook();
    }

    @Then("I should be taken to the booking section")
    public void verifyBookingSection() {
        Assert.assertEquals(homePage.getCurrentUrl(), START_URL + "/#booking",
                "Expected the Book now link to navigate to the booking section");
        Assert.assertTrue(homePage.isBookingSectionDisplayed(),
                "Expected the booking section to be visible");
    }

    @After
    public void closeBrowser() {
        MyDriver.quitDriver();
    }
}
