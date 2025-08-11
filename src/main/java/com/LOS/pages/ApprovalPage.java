package com.LOS.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class ApprovalPage {
    @FindBy(id = "approveBtn") WebElement approveButton;
    @FindBy(id = "approveMsg") WebElement approveMsg;

    public ApprovalPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void approveLoan() {
        approveButton.click();
    }

    public boolean isApprovalMessageDisplayed() {
        return approveMsg.isDisplayed();
    }
}
