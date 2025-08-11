package com.LOS.stepdefinitions;

import com.LOS.pages.ApprovalPage;
import com.LOS.base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ApprovalSteps {
    ApprovalPage approvalPage;

    @When("user clicks on approve button")
    public void user_approves_loan() {
        approvalPage = new ApprovalPage(BaseTest.driver);
        approvalPage.approveLoan();
    }

    @Then("loan should be approved successfully")
    public void verify_approval() {
        Assert.assertTrue(approvalPage.isApprovalMessageDisplayed());
    }
}
