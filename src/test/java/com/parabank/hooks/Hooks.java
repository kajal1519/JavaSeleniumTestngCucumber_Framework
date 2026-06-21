package com.parabank.hooks;

import com.parabank.base.DriverFactory;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.AdminPage;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Hooks {
    private static WebDriver driver;
    private static HomePage homePage;
    private static RegisterPage registerPage;
    private static LoginPage loginPage;
    private static AccountsOverviewPage accountsOverviewPage;
    private static AdminPage adminPage;

    @Before
    public void setUp() {
        createOutputDirectories();
        DriverFactory.initializeDriver();
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        registerPage = new RegisterPage(driver);
        loginPage = new LoginPage(driver);
        accountsOverviewPage = new AccountsOverviewPage(driver);
        adminPage = new AdminPage(driver);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, "failed-" + sanitizeScenarioName(scenario.getName()));
            attachScreenshotToScenario(scenario, screenshotPath);
        }

        if (!scenario.isFailed()
                && scenario.getName().equals("Register a new user login fetch account amount and cleanup test data")
                && adminPage != null) {
            try {
                adminPage.cleanDatabase();
            } catch (Exception exception) {
                System.out.println("Cleanup warning: ParaBank database cleanup could not be completed. "
                        + exception.getMessage());
            }
        }

        DriverFactory.quitDriver();
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static HomePage getHomePage() {
        return homePage;
    }

    public static RegisterPage getRegisterPage() {
        return registerPage;
    }

    public static LoginPage getLoginPage() {
        return loginPage;
    }

    public static AccountsOverviewPage getAccountsOverviewPage() {
        return accountsOverviewPage;
    }

    private void createOutputDirectories() {
        new File("screenshots").mkdirs();
        new File("reports").mkdirs();
    }

    private String sanitizeScenarioName(String scenarioName) {
        return scenarioName.replaceAll("[^a-zA-Z0-9]+", "_").replaceAll("^_|_$", "");
    }

    private void attachScreenshotToScenario(Scenario scenario, String screenshotPath) {
        try {
            byte[] screenshotBytes = Files.readAllBytes(new File(screenshotPath).toPath());
            scenario.attach(screenshotBytes, "image/png", screenshotPath);
        } catch (IOException exception) {
            System.out.println("Unable to attach screenshot to scenario: " + exception.getMessage());
        }
    }
}
