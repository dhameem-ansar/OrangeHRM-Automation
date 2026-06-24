package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * Page Object for OrangeHRM Login page.
 */
public class LoginPage extends BasePage {

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    // Alert shown on invalid credentials (e.g. wrong username/password)
    @FindBy(css = ".oxd-alert-content-text")
    private WebElement alertErrorMessage;

    // Field-level validation shown when a required field is left empty
    @FindBy(css = ".oxd-input-field-error-message, .oxd-text--span")
    private List<WebElement> fieldValidationMessages;

    // OrangeHRM logo on login page
    @FindBy(css = ".orangehrm-login-branding img")
    private WebElement logo;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        log.info("Entering username: {}", username);
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        log.info("Entering password");
        type(passwordField, password);
    }

    public DashboardPage clickLoginButton() {
        log.info("Clicking login button");
        click(loginButton);
        return new DashboardPage(driver);
    }

    public LoginPage clickLoginExpectingFailure() {
        click(loginButton);
        return this;
    }

    /**
     * Returns the alert-level error message (e.g. "Invalid credentials").
     */
    public String getAlertErrorMessage() {
        return getText(alertErrorMessage);
    }

    /**
     * Returns true if any field-level validation message is shown.
     * Used when a required field is empty and no alert-level error appears.
     */
    public boolean isFieldValidationDisplayed() {
        return fieldValidationMessages.stream().anyMatch(WebElement::isDisplayed);
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(logo);
    }

    /** Convenience method: full login in one call. */
    public DashboardPage loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return clickLoginButton();
    }
}
