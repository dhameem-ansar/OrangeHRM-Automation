package com.orangehrm.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures screenshots and saves them to the reports/screenshots folder.
 */
public class ScreenshotUtils {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_DIR = "reports/screenshots/";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    private ScreenshotUtils() {
        // Utility class — no instantiation
    }

    /**
     * Takes a screenshot and returns its absolute file path.
     *
     * @param driver   WebDriver instance
     * @param testName Name used in the filename
     * @return absolute path of the saved screenshot
     */
    public static String capture(WebDriver driver, String testName) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String fileName = testName + "_" + timestamp + ".png";
        Path destination = Paths.get(SCREENSHOT_DIR + fileName);

        try {
            Files.createDirectories(destination.getParent());
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination);
            log.info("Screenshot saved: {}", destination.toAbsolutePath());
        } catch (IOException e) {
            log.error("Failed to save screenshot for test: {}", testName, e);
        }

        return destination.toAbsolutePath().toString();
    }
}
