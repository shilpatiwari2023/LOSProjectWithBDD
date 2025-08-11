package com.LOS.runners;

import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.LOS.stepdefinitions", "com.LOS.hooks"},
        plugin = {
                "pretty",
                "html:reports/cucumber-html-report.html",
                "json:reports/cucumber.json"
        },
        monochrome = true
)
public class TestRunner {
}

