package com.pages;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.setup.BaseSteps;
import com.stepdefinition.StepDefinitions;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a[text()='Top Deals']")
	WebElement topDeals;

	@FindBy(xpath = "//h3[text() = 'Get the latest deals and more.']")
	WebElement getLatestDeals;

	@FindBy(xpath = "//span[text() = 'Thanks!']")
	WebElement confirmationMessage;

	@FindBy(xpath = "//p[text() = 'Please enter a valid email address.']")
	WebElement errorMessage;

	public void navigateToTopDeals() {
		BaseSteps.setImplicitWait(10);
		topDeals.click();
	}

	public void goToGetLatestDeals() {
		Actions action = new Actions(driver);
		action.scrollByAmount(0, 5900).perform();
		action.scrollToElement(getLatestDeals);
	}

	public String[] getInvalidEmailsFromExcel(String filePath, String sheetName, int numberOfEmails)
			throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet(sheetName);

		String[] invalidEmails = new String[numberOfEmails];
		for (int i = 0; i < numberOfEmails; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell cell = row.getCell(0);
			invalidEmails[i] = cell.getStringCellValue();
		}

		workbook.close();
		fis.close();
		return invalidEmails;
	}

	public void testInvalidEmails(String[] emails, WebDriver driver) throws InterruptedException, IOException {
		WebDriverWait wait = BaseSteps.getExplicitWait(10);

		for (int i = 0; i < emails.length; i++) {
			String email = emails[i];

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("email-signup-input")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("email-signup-button")));

			WebElement textInput = driver.findElement(By.className("email-signup-input"));
			WebElement submitButton = driver.findElement(By.className("email-signup-button"));

			textInput.clear();
			textInput.sendKeys(email);
			submitButton.click();

			Thread.sleep(2000);
			BaseSteps.takeScreenshot("InvalidEmail_" + i);

			StepDefinitions sd = new StepDefinitions();
			sd.the_user_should_see_an_error_message();
			if (i == 0) {
				driver.navigate().refresh();
			}
		}
	}

	public String[] getValidEmailsFromExcel(String filePath, int sheetNumber, int numberOfEmails) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheetAt(sheetNumber);

		String[] validEmails = new String[numberOfEmails];
		for (int i = 0; i < numberOfEmails; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell cell = row.getCell(2);
			validEmails[i] = cell.getStringCellValue();
		}

		workbook.close();
		fis.close();
		return validEmails;
	}

	public void testValidEmails(String[] emails, WebDriver driver) throws InterruptedException, IOException {
		WebDriverWait wait = BaseSteps.getExplicitWait(10);

		for (int i = 0; i < emails.length; i++) {
			String email = emails[i];

			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("email-signup-input")));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("email-signup-button")));

			WebElement textInput = driver.findElement(By.className("email-signup-input"));
			WebElement submitButton = driver.findElement(By.className("email-signup-button"));

			textInput.clear();
			textInput.sendKeys(email);
			submitButton.click();

			Thread.sleep(2000);
			BaseSteps.takeScreenshot("InvalidEmail_" + i);

			StepDefinitions sd = new StepDefinitions();
			sd.the_user_should_see_a_confirmation_message();
			if (i == 0) {
				driver.navigate().refresh();
			}
		}
	}

	public boolean isErrorMessageDisplayed(String expectedMessage) {
		WebDriver driver = BaseSteps.driver;
		WebElement errorMessageElement = driver.findElement(By.xpath("//p[text() = '" + expectedMessage + "']"));
		return errorMessageElement.isDisplayed();
	}

}
