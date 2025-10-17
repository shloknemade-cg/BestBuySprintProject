package com.setup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseSteps {
	public static WebDriver driver;

	// This method helps us to initialize the WebDriver
	public static void initializeDriver() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	// This method gives us to set an implicit wait time
	public static void setImplicitWait(long seconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
	}

	// This method will help us to get an explicit wait time
	public static WebDriverWait getExplicitWait(long seconds) {
		return new WebDriverWait(driver, Duration.ofSeconds(seconds));
	}

	// This method helps us to capture and store screenshots in a folder
	public static void takeScreenshot(String name) throws IOException {
		// First we make sure that directory exists
		File directory = new File("./screenshots/");
		if (!directory.exists()) {
			directory.mkdirs(); // The we create the directory if it doesn't exist
		}

		// And then we capture and save the screenshot
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File(directory, name + ".png");
		FileUtils.copyFile(src, dest);
	}

}
