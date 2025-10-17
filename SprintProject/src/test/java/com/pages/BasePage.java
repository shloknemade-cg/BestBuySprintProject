package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.setup.BaseSteps;

public class BasePage {
	protected WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = BaseSteps.driver;
		PageFactory.initElements(driver, this);
	}

	public void openWebPage() {
		driver.get("https://www.bestbuy.com/");
	}

	@FindBy(xpath = "/html/body/div[2]/div/div/div/div[1]/div[2]/a[2]/img")
	WebElement usaImage;

	public void clickUSA() {
		usaImage.click();
	}

}
