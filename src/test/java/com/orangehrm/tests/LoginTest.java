package com.orangehrm.tests;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test cases for OrangeHRM Login functionality.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.getAdminUsername(),
                ConfigReader.getAdminPassword()
        );

        Assert.assertTrue(dashboard.isDashboardDisplayed(),
                "Dashboard should be visible after successful login");
    }

    @Test(description = "Verify login page logo is displayed")
    public void testLoginPageLogoIsDisplayed() {
        Assert.assertTrue(loginPage.isLogoDisplayed(),
                "OrangeHRM logo should be visible on the login page");
    }

    @Test(description = "Verify alert error message on invalid credentials")
    public void testInvalidCredentialsShowsError() {
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLoginExpectingFailure();

        String error = loginPage.getAlertErrorMessage();
        Assert.assertEquals(error, "Invalid credentials",
                "Error message should match expected text");
    }

    @Test(description = "Verify field validation appears when username is empty")
    public void testEmptyUsernameShowsValidation() {
        loginPage.enterUsername("");
        loginPage.enterPassword(ConfigReader.getAdminPassword());
        loginPage.clickLoginExpectingFailure();

        Assert.assertTrue(loginPage.isFieldValidationDisplayed(),
                "Field validation message should appear when username is empty");
    }

    @Test(description = "Verify logout functionality")
    public void testLogout() {
        DashboardPage dashboard = loginPage.loginAs(
                ConfigReader.getAdminUsername(),
                ConfigReader.getAdminPassword()
        );

        LoginPage loggedOutPage = dashboard.logout();

        Assert.assertTrue(loggedOutPage.isLogoDisplayed(),
                "User should be redirected to login page after logout");
    }
}
