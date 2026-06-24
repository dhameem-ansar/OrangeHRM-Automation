package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object for OrangeHRM Dashboard page.
 */
public class DashboardPage extends BasePage {

    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement pageHeader;

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userDropdown;

    @FindBy(css = "a[href='/web/index.php/auth/logout']")
    private WebElement logoutOption;

    @FindBy(css = ".oxd-grid-item--gutters")
    private WebElement dashboardWidget;

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardWidget);
    }

    public LoginPage logout() {
        log.info("Logging out");
        click(userDropdown);
        click(logoutOption);
        return new LoginPage(driver);
    }
}
