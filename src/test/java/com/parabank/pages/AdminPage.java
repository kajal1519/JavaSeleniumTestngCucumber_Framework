package com.parabank.pages;

import com.parabank.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AdminPage extends BasePage {
    private final String adminUrl = ConfigReader.getProperty("adminUrl");
    private final By body = By.tagName("body");

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void cleanDatabase() {
        driver.get(adminUrl);
        wait.until(driver -> driver.findElement(body).getText().contains("Administration"));

        List<By> cleanLocators = List.of(
                By.cssSelector("input[value='Clean']"),
                By.cssSelector("input[value*='Clean']"),
                By.xpath("//button[contains(translate(., 'CLEAN', 'clean'), 'clean')]"),
                By.xpath("//a[contains(translate(., 'CLEAN', 'clean'), 'clean')]")
        );

        for (By locator : cleanLocators) {
            List<WebElement> elements = driver.findElements(locator);
            for (WebElement element : elements) {
                if (element.isDisplayed()) {
                    element.click();
                    wait.until(driver -> driver.findElement(body).getText().contains("Administration"));
                    System.out.println("ParaBank database cleaned after positive scenario.");
                    return;
                }
            }
        }

        System.out.println("Cleanup warning: ParaBank clean database control was not found.");
    }
}
