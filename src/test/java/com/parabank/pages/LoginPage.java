package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginPage extends BasePage {
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton = By.cssSelector("input[value='Log In']");
    private final By rightPanel = By.id("rightPanel");
    private final By logoutLink = By.cssSelector("a[href*='logout.htm']");
    private final By errorMessage = By.cssSelector("#rightPanel .error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }

    public void logout() {
        if (isVisible(logoutLink)) {
            click(logoutLink);
        } else {
            driver.get("https://parabank.parasoft.com/parabank/logout.htm");
        }
        Assert.assertTrue(isVisible(loginButton), "Login button is not visible after logout.");
    }

    public boolean isLoginSuccessful() {
        try {
            wait.until(driver -> driver.findElement(rightPanel).getText().contains("Accounts Overview"));
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    public void verifyLoginSuccessful() {
        wait.until(driver -> driver.findElement(rightPanel).getText().contains("Accounts Overview")
                || driver.findElement(rightPanel).getText().contains("The username and password could not be verified"));

        if (isVisible(errorMessage)) {
            Assert.fail("Login failed. Error message: " + getText(errorMessage));
        }

        Assert.assertTrue(getText(rightPanel).contains("Accounts Overview"), "Accounts Overview page is not displayed.");
    }

    public String getLoginFailureMessage() {
        return getText(errorMessage);
    }

    public void verifyLoginFailureMessageDisplayed() {
        String message = getLoginFailureMessage();
        Assert.assertTrue(message.contains("The username and password could not be verified"),
                "Expected invalid login error is not displayed. Actual message: " + message);
        System.out.println("Login failed as expected. Error message: " + message);
    }
}
