package com.rebelfoods.eatsure.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/java/resources/features",
        glue = {
            "com.rebelfoods.eatsure.stepDefinition",
            "com.rebelfoods.eatsure.hooks"
        },
        //tags = "@Test",
        plugin = {
                "pretty",
                "json:target/jsonReports/cucumber-reports.json",
                "html:target/custom-reports/cucumber-htmlreports.html",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        monochrome = true
)
public class RunnerTest extends AbstractTestNGCucumberTests{
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
