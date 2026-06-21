package com.parabank.stepdefinitions;

import com.parabank.hooks.Hooks;
import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.RegisterPage;
import com.parabank.utils.ScreenshotUtil;
import com.parabank.utils.TestData;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ParaBankSteps {
    @Given("user launches ParaBank application")
    public void userLaunchesParaBankApplication() {
        HomePage homePage = Hooks.getHomePage();
        homePage.navigateToApplication();
        homePage.verifyHomePageDisplayed();
    }

    @When("user opens the registration page")
    public void userOpensTheRegistrationPage() {
        HomePage homePage = Hooks.getHomePage();
        RegisterPage registerPage = Hooks.getRegisterPage();
        homePage.clickRegisterLink();
        registerPage.verifyRegisterPageDisplayed();
    }

    @And("user registers with valid fixed details")
    public void userRegistersWithValidFixedDetails() {
        RegisterPage registerPage = Hooks.getRegisterPage();
        registerPage.fillRegistrationFormWithValidDetails();
        registerPage.submitRegistrationForm();
    }

    @Then("user account should be created successfully")
    public void userAccountShouldBeCreatedSuccessfully() {
        HomePage homePage = Hooks.getHomePage();
        RegisterPage registerPage = Hooks.getRegisterPage();
        LoginPage loginPage = Hooks.getLoginPage();
        AccountsOverviewPage accountsOverviewPage = Hooks.getAccountsOverviewPage();
        String registrationStatus = registerPage.verifyAccountCreatedOrDuplicateUser();

        if ("duplicate".equals(registrationStatus)) {
            homePage.navigateToApplication();
            loginPage.login(TestData.USERNAME, TestData.PASSWORD);
            if (!loginPage.isLoginSuccessful()) {
                throw new AssertionError("Username already exists, but login failed with configured password.");
            }
        }

        accountsOverviewPage.navigateToAccountsOverview();
        accountsOverviewPage.verifyAccountsOverviewDisplayed();
    }

    @When("user logs out from ParaBank")
    public void userLogsOutFromParaBank() {
        LoginPage loginPage = Hooks.getLoginPage();
        loginPage.logout();
    }

    @And("user logs in with registered credentials")
    public void userLogsInWithRegisteredCredentials() {
        HomePage homePage = Hooks.getHomePage();
        LoginPage loginPage = Hooks.getLoginPage();
        homePage.navigateToApplication();
        homePage.verifyHomePageDisplayed();
        loginPage.login(TestData.USERNAME, TestData.PASSWORD);
    }

    @Then("user should be logged in successfully")
    public void userShouldBeLoggedInSuccessfully() {
        LoginPage loginPage = Hooks.getLoginPage();
        AccountsOverviewPage accountsOverviewPage = Hooks.getAccountsOverviewPage();
        loginPage.verifyLoginSuccessful();
        accountsOverviewPage.verifyAccountsOverviewDisplayed();
    }

    @And("user should fetch and print the account amount")
    public void userShouldFetchAndPrintTheAccountAmount() {
        AccountsOverviewPage accountsOverviewPage = Hooks.getAccountsOverviewPage();
        accountsOverviewPage.printAccountAmount();
    }

    @And("user should capture positive execution screenshot")
    public void userShouldCapturePositiveExecutionScreenshot() {
        ScreenshotUtil.captureScreenshot(Hooks.getDriver(), "parabank-login-success");
    }

    @When("user logs in with invalid credentials")
    public void userLogsInWithInvalidCredentials() {
        LoginPage loginPage = Hooks.getLoginPage();
        loginPage.login(TestData.INVALID_USERNAME, TestData.INVALID_PASSWORD);
    }

    @Then("user should see login failure message")
    public void userShouldSeeLoginFailureMessage() {
        LoginPage loginPage = Hooks.getLoginPage();
        loginPage.verifyLoginFailureMessageDisplayed();
    }

    @And("user should capture negative execution screenshot")
    public void userShouldCaptureNegativeExecutionScreenshot() {
        ScreenshotUtil.captureScreenshot(Hooks.getDriver(), "negative-login-failure");
    }

    @And("user submits registration form without entering mandatory details")
    public void userSubmitsRegistrationFormWithoutEnteringMandatoryDetails() {
        RegisterPage registerPage = Hooks.getRegisterPage();
        registerPage.submitEmptyRegistrationForm();
    }

    @Then("user should see registration validation errors")
    public void userShouldSeeRegistrationValidationErrors() {
        RegisterPage registerPage = Hooks.getRegisterPage();
        registerPage.verifyMandatoryFieldValidationErrors();
        ScreenshotUtil.captureScreenshot(Hooks.getDriver(), "negative-registration-validation");
    }
}
