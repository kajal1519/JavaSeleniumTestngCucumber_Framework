package com.parabank.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public final class ScreenshotUtil {
    private ScreenshotUtil() {
    }

    public static String captureScreenshot(WebDriver driver, String fileNamePrefix) {
        File screenshotsDirectory = new File("screenshots");
        if (!screenshotsDirectory.exists() && !screenshotsDirectory.mkdirs()) {
            throw new RuntimeException("Unable to create screenshots directory.");
        }

        String screenshotPath = "screenshots/" + fileNamePrefix + "-" + System.currentTimeMillis() + ".png";
        File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destinationFile = new File(screenshotPath);

        try {
            Files.copy(sourceFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            throw new RuntimeException("Unable to save screenshot: " + screenshotPath, exception);
        }

        return screenshotPath;
    }
}
