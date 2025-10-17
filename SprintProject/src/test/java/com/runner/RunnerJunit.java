package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resource/Features/AddIphoneToCart.feature", glue = { "com.stepdefinition",
		"com.setup" }, plugin = { "pretty", "html:target/cucumber-report.html" })
public class RunnerJunit {

}
