package com.LOS.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoanApplicationPage {
    @FindBy(id = "loanAmount") WebElement loanAmount;
    @FindBy(id = "loanTerm") WebElement loanTerm;
    @FindBy(id = "submitLoan")
    WebElement submitButton;

    public LoanApplicationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void enterLoanDetails(String amount, String term) {
        loanAmount.sendKeys(amount);
        loanTerm.sendKeys(term);
    }

    public void submitLoanApplication() {
        submitButton.click();
    }
}
