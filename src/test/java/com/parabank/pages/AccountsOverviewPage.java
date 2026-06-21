package com.parabank.pages;

import com.parabank.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;
import java.util.regex.Pattern;

public class AccountsOverviewPage extends BasePage {
    private final String accountsOverviewUrl = ConfigReader.getProperty("accountsOverviewUrl");
    private final By rightPanel = By.id("rightPanel");
    private final By accountsTable = By.id("accountTable");
    private final Pattern amountPattern = Pattern.compile("\\$?\\d[\\d,]*\\.\\d{2}");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToAccountsOverview() {
        driver.get(accountsOverviewUrl);
    }

    public void verifyAccountsOverviewDisplayed() {
        wait.until(driver -> driver.findElement(rightPanel).getText().contains("Accounts Overview"));
        Assert.assertTrue(isVisible(accountsTable), "Accounts Overview table is not visible.");
    }

    public String getFirstAccountAmount() {
        verifyAccountsOverviewDisplayed();
        wait.until(driver -> !driver.findElements(By.cssSelector("#accountTable tbody td")).isEmpty());

        List<WebElement> cells = driver.findElements(By.cssSelector("#accountTable tbody td"));
        for (WebElement cell : cells) {
            String text = cell.getText().trim();
            List<WebElement> accountLinks = cell.findElements(By.tagName("a"));
            if (amountPattern.matcher(text).find() && accountLinks.isEmpty()) {
                return text;
            }
        }

        throw new RuntimeException("Account amount was not found on the Accounts Overview page.");
    }

    public void printAccountAmount() {
        String amount = getFirstAccountAmount();
        System.out.println("Account amount displayed after login: " + amount);
    }
}
