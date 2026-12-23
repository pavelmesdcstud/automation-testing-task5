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
    private boolean pastCheckInDateSelectable;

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

    @When("I try to select a past date as the check-in date")
    public void trySelectPastCheckInDate() {
        pastCheckInDateSelectable = homePage.isPastCheckInDateSelectable();
    }

    @Then("the past check-in date should not be accepted")
    public void verifyPastCheckInDateRejected() {
        Assert.assertFalse(pastCheckInDateSelectable,
                "Bug-1: the check-in date picker allowed selecting a past date, "
                        + "check-in input value: " + homePage.getCheckInInputValue());
    }

    @When("I click the footer {string} quick link")
    public void clickFooterQuickLink(String linkText) {
        homePage.clickFooterQuickLink(linkText);
    }

    @Then("I should be taken to the {string} section")
    public void verifyFooterQuickLinkSection(String section) {
        Assert.assertTrue(homePage.getCurrentUrl().contains("#" + section),
                "Bug-2: the footer quick link did not navigate to the #"
                        + section + " section, current URL: " + homePage.getCurrentUrl());
    }

    @After
    public void closeBrowser() {
        MyDriver.quitDriver();
    }
}
