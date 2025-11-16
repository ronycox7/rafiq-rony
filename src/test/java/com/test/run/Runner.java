package com.test.run;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "./src/main/resources/Login.feature", // Path to your feature files
    glue = "com.cucumber.bdd.login", // Package where your step definitions are located
    plugin = {"json:target/cucumber.json"}, // Reporting options
  //  tags = "@Smoke", // Optional: run only scenarios with specific tags
    monochrome = true // Optional: make console output more readable
)
public class Runner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true) // Enable parallel execution for scenarios
    public Object[][] scenarios() {
        return super.scenarios();
    }
}





