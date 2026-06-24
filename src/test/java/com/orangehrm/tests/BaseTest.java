package com.orangehrm.tests;

import com.aventstack.extentreports.Status;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.DriverManager;
import com.orangehrm.utils.ExtentReportManager;
import com.orangehrm.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

/**
 * Base class for all test classes.
 * Handles driver setup/teardown and Extent Reports lifecycle.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeSuite
    public void initReport() {
        ExtentReportManager.getInstance();
    }

    @BeforeMethod
    public void setUp(Method method) {
        DriverManager.initDriver();
        driver = DriverManager.getDriver();

        // Create Extent test node
        var extentTest = ExtentReportManager.getInstance()
                .createTest(method.getName());
        ExtentReportManager.setTest(extentTest);

        driver.get(ConfigReader.getBaseUrl());
        loginPage = new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        var extentTest = ExtentReportManager.getTest();

        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtils.capture(driver, result.getName());
            extentTest.fail(result.getThrowable())
                      .addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            extentTest.log(Status.PASS, "Test passed");
        } else {
            extentTest.log(Status.SKIP, "Test skipped");
        }

        DriverManager.quitDriver();
    }

    @AfterSuite
    public void flushReport() {
        ExtentReportManager.flushReports();
    }
}
