package com.parabank.pages;

import com.parabank.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage extends BasePage {
    private final String baseUrl = ConfigReader.getProperty("baseUrl");
    private final By registerLink = By.linkText("Register");
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("input[value='Log In']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToApplication() {
        driver.get(baseUrl);
    }

    public void verifyHomePageDisplayed() {
        Assert.assertTrue(isVisible(usernameField), "Username field is not visible on ParaBank home page.");
        Assert.assertTrue(isVisible(passwordField), "Password field is not visible on ParaBank home page.");
        Assert.assertTrue(isVisible(loginButton), "Login button is not visible on ParaBank home page.");
        Assert.assertTrue(isVisible(registerLink), "Register link is not visible on ParaBank home page.");
    }

    public void clickRegisterLink() {
        click(registerLink);
    }
}
