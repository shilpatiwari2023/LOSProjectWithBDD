package com.LOS.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class DocumentUploadPage {
    @FindBy(id = "uploadInput") WebElement uploadInput;
    @FindBy(id = "uploadBtn") WebElement uploadButton;

    public DocumentUploadPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    public void uploadDocument(String filePath) {
        uploadInput.sendKeys(filePath);
        uploadButton.click();
    }

    public boolean isUploadSuccessMessageVisible() {
        // Check for success message (replace with actual logic)
        return true;
    }
}
