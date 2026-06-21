package com.parabank.pages;

import com.parabank.utils.TestData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class RegisterPage extends BasePage {
    private final By rightPanel = By.id("rightPanel");
    private final By firstNameField = By.name("customer.firstName");
    private final By lastNameField = By.name("customer.lastName");
    private final By addressField = By.name("customer.address.street");
    private final By cityField = By.name("customer.address.city");
    private final By stateField = By.name("customer.address.state");
    private final By zipCodeField = By.name("customer.address.zipCode");
    private final By phoneNumberField = By.name("customer.phoneNumber");
    private final By ssnField = By.name("customer.ssn");
    private final By usernameField = By.name("customer.username");
    private final By passwordField = By.name("customer.password");
    private final By confirmPasswordField = By.name("repeatedPassword");
    private final By registerButton = By.cssSelector("input[value='Register']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void verifyRegisterPageDisplayed() {
        Assert.assertTrue(isVisible(firstNameField), "Registration page first name field is not visible.");
        Assert.assertTrue(getText(rightPanel).contains("Signing up is easy!"), "Register page heading is not displayed.");
    }

    public void fillRegistrationFormWithValidDetails() {
        type(firstNameField, TestData.FIRST_NAME);
        type(lastNameField, TestData.LAST_NAME);
        type(addressField, TestData.ADDRESS);
        type(cityField, TestData.CITY);
        type(stateField, TestData.STATE);
        type(zipCodeField, TestData.ZIP_CODE);
        type(phoneNumberField, TestData.PHONE_NUMBER);
        type(ssnField, TestData.SSN);
        type(usernameField, TestData.USERNAME);
        type(passwordField, TestData.PASSWORD);
        type(confirmPasswordField, TestData.PASSWORD);
    }

    public void submitRegistrationForm() {
        click(registerButton);
    }

    public void submitEmptyRegistrationForm() {
        click(registerButton);
    }

    public String verifyAccountCreatedOrDuplicateUser() {
        String panelText = getText(rightPanel);
        if (panelText.contains("This username already exists")) {
            System.out.println("Username already exists. Logging in with existing user so the test can continue.");
            return "duplicate";
        }

        Assert.assertTrue(panelText.contains("Your account was created successfully"),
                "Account creation success message is not displayed. Actual text: " + panelText);
        Assert.assertTrue(panelText.contains("You are now logged in"),
                "User is not logged in after successful registration. Actual text: " + panelText);
        return "created";
    }

    public void verifyMandatoryFieldValidationErrors() {
        String panelText = getText(rightPanel);
        Assert.assertTrue(panelText.contains("First name is required"), "First name validation error is missing.");
        Assert.assertTrue(panelText.contains("Last name is required"), "Last name validation error is missing.");
        Assert.assertTrue(panelText.contains("Address is required"), "Address validation error is missing.");
        Assert.assertTrue(panelText.contains("City is required"), "City validation error is missing.");
        Assert.assertTrue(panelText.contains("State is required"), "State validation error is missing.");
        Assert.assertTrue(panelText.contains("Zip Code is required"), "Zip Code validation error is missing.");
        Assert.assertTrue(panelText.contains("Social Security Number is required"), "SSN validation error is missing.");
        Assert.assertTrue(panelText.contains("Username is required"), "Username validation error is missing.");
        Assert.assertTrue(panelText.contains("Password is required"), "Password validation error is missing.");
        Assert.assertTrue(panelText.contains("Password confirmation is required"), "Confirm password validation error is missing.");
    }
}
