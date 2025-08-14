package com.Flipkart.CucumberClass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "C:\\Users\\2261164\\eclipse-workspace\\FlipkartProjectForCucumber\\src\\test\\resources\\Features\\AddingProductToCart.feature", 
		plugin = {"pretty",
				"html:target/jsonReports/cucumber-report.html",
				"junit:target/jsonReports/cucumber-report.xml",
				"json:target/jsonReports/cucumber-report.json",
				"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"}, 
		glue = {"com.Flipkart.StepDefinitions"},
		tags = ("@AddingProductToTheCart"))

public class TestRunner {
	
	


}
