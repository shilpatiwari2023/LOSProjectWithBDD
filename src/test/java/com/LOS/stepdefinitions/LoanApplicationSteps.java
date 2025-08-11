package com.LOS.stepdefinitions;

import com.LOS.hooks.Hooks;
import com.LOS.pages.DashboardPage;
import com.LOS.pages.LoanApplicationPage;
import com.LOS.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoanApplicationSteps {
    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;
    LoanApplicationPage loanPage;

    @Given("user is on the login page")
    public void user_is_on_the_login_page() {
        driver = Hooks.getDriver();
        driver.get(ConfigReader.getProperty("url"));
    }

    @When("user logs in with username {string} and password {string}")
    public void login(String username, String password) {
        loginPage = new LoginPage(driver);
        loginPage.loginToApp(username, password);
    }

    @When("user navigates to loan application form")
    public void goToLoanForm() {
        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToLoanApplication();
    }

    @When("user fills the form with firstname {string}, lastname {string}, amount {string}")
    public void fillLoanForm(String fName, String lName, String amount) {
        loanPage = new LoanApplicationPage(driver);
        loanPage.fillLoanForm(fName, lName, amount);
    }

    @Then("loan application should be submitted successfully")
    public void verifySubmission() {
        Assert.assertTrue(loanPage.isApplicationSubmitted());
    }
}
