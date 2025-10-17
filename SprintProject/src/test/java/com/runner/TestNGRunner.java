package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "classpath:Features", glue = "com.stepdefinition", plugin = { "pretty",
		"html:target/cucumber-report.html", "json:target/cucumber-report.json",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" })
public class TestNGRunner extends AbstractTestNGCucumberTests {

}