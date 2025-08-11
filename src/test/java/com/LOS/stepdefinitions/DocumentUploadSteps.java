package com.LOS.stepdefinitions;

import com.LOS.pages.DocumentUploadPage;
import com.LOS.base.BaseTest;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class DocumentUploadSteps {
    DocumentUploadPage uploadPage;

    @When("user uploads document with path {string}")
    public void user_uploads_document(String path) {
        uploadPage = new DocumentUploadPage(BaseTest.driver);
        uploadPage.uploadDocument(path);
    }

    @Then("document should be uploaded successfully")
    public void verify_document_upload() {
        Assert.assertTrue(uploadPage.isUploadSuccessMessageVisible());
    }
}
