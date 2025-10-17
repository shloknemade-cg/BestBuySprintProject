package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.setup.BaseSteps;

public class TopDealsPage extends BasePage {

	public TopDealsPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//*[@id=\"deals-flex-carousel\"]/div[1]/div/div/ul/li[3]/div/a/p")
	WebElement iPhoneSection;

	@FindBy(xpath = "//p[text()='Apple']")
	WebElement appleSection;

	@FindBy(id = "condition_facet-Pre-Owned-1")
	WebElement preOwnedCheckBox;

	@FindBy(id = "currentprice_facet-$150-$199.99-0")
	WebElement priceCheckBox;

	@FindBy(xpath = "//button[text()='Add to cart']")
	WebElement addToCartButton;

	@FindBy(xpath = "//span[@class = 'added-to-cart']")
	WebElement addedToCartStatus;

	@FindBy(xpath = "/html/body/div[2]/main/div[2]/div/div/div[1]/div/div/div[20]/div/div/div/div/div/div[1]/p/a")
	WebElement clearanceSection;

	@FindBy(css = "div[role='button'][tabindex='0']")
	WebElement dropDown;

	@FindBy(xpath = "//span[text()='Price Low to High']")
	WebElement priceLowToHigh;

	@FindBy(xpath = "/html/body/div[5]/div/div[3]/div[1]/div[8]/ul/li[1]/div/div[2]/div[1]/div[2]/div/div/a/h2")
	WebElement lowestPriceItemName;

	@FindBy(xpath = "//*[@id=\"main-results\"]/ul/li[1]/div/div[2]/div[2]/div/div[2]/div/div/div[1]/div/div[1]/div[2]/div/div/div/div/div[1]/span")
	WebElement lowestPriceItemPrice;

	public void clickIphoneSection() {
		iPhoneSection.click();
	}

	public void clickAppleSection() {
		appleSection.click();
	}

	public void clickCheckBoxes() {
		preOwnedCheckBox.click();
		priceCheckBox.click();
	}

	public void addFirstIphoneToCart() {
		WebDriverWait wait = BaseSteps.getExplicitWait(15);
		wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
		addToCartButton.click();
	}

	public String addedToCartStatus() throws InterruptedException {
		WebDriverWait wait = BaseSteps.getExplicitWait(10);
		wait.until(ExpectedConditions.visibilityOfAllElements(addedToCartStatus));
		String status = addedToCartStatus.getText();
		System.out.println("Cart Status: " + status);
		Thread.sleep(2000);
		return status;
	}

	public void clickClearanceSection() throws InterruptedException {
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 6250).perform();
		Thread.sleep(2000);
		WebDriverWait wait = BaseSteps.getExplicitWait(10);
		wait.until(ExpectedConditions.visibilityOfAllElements(clearanceSection));
		clearanceSection.click();
	}

	public void clickDropDownAndSelectPriceLowtoHigh() {
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 700).perform();
		dropDown.click();
		priceLowToHigh.click();
		action.scrollByAmount(0, 700).perform();
	}

	public void getDetailsOfItemWithLowestPrice() {
		WebDriverWait wait = BaseSteps.getExplicitWait(10);
		wait.until(ExpectedConditions.visibilityOfAllElements(lowestPriceItemName));
		String itemName = lowestPriceItemName.getText();

		wait.until(ExpectedConditions.visibilityOfAllElements(lowestPriceItemPrice));
		String itemPrice = lowestPriceItemPrice.getText();

		System.out.println("Found the item with the lowest price in the clearance sale!!");
		System.out.println("The item is: " + itemName + " and the price is: " + itemPrice);
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 700).perform();
	}

}
