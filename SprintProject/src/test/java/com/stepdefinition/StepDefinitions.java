package com.stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.pages.BasePage;
import com.pages.HomePage;
import com.pages.TopDealsPage;
import com.setup.BaseSteps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions {
	WebDriver driver;
	BasePage base;
	HomePage homePage;
	TopDealsPage dealsPage;

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method
	 * helps to perform the basic initialization steps of the WebDriver and it
	 * executes before every scenario.
	 */
	@Before()
	public void init() throws InterruptedException {
		BaseSteps.initializeDriver();
		driver = BaseSteps.driver;
		dealsPage = new TopDealsPage(this.driver);
		base = new BasePage(this.driver);
		homePage = new HomePage(this.driver);
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This is just
	 * another additional method to open the web browser.
	 */
	@Given("the user opens the browser")
	public void the_user_opens_the_browser() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("Opening browser...");
		base.openWebPage();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method
	 * helps user to open the given url in the browser and this method also selects
	 * USA as the region on the BestBuy website.
	 */
	@Given("the user navigates to {string}")
	public void the_user_navigates_to(String string) {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("Opening " + string + " in the browser");
		BaseSteps.setImplicitWait(10);
//		BasePage.openWebPage();
		base.clickUSA();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method
	 * helps user to navigate to Top Deals section and Iphone Section.
	 */
	@When("the user clicks on {string}")
	public void the_user_clicks_on(String string) {
		// Write code here that turns the phrase above into concrete actions
		if (string.equals("Top Deals")) {
			homePage.navigateToTopDeals();
			System.out.println("Navigating to " + string);
		} else {
			dealsPage.clickIphoneSection();
		}
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method just
	 * shows whether the Top Deals page is displayed or not.
	 */
	@Then("the Top Deals page should be displayed")
	public void the_top_deals_page_should_be_displayed() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		System.out.println("On the Top Deals Page");
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method
	 * clicks the Apple Section under the Top Deals Section.
	 */
	@When("the user selects {string} from the Top Deals section")
	public void the_user_selects_from_the_top_deals_section(String string) {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		dealsPage.clickAppleSection();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method just
	 * shows whether the Apple Deals page is displayed or not.
	 */
	@Then("the Apple Deals page should be displayed")
	public void the_apple_deals_page_should_be_displayed() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		System.out.println("Top Deals on Apple products");
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade Reviewed by: Ravindher Kotte Motive: This method
	 * helps to check the checkboxes "Pre-Owned" and "$150-$199.99".
	 */
	@When("selects preferences using checkboxes")
	public void selects_preferences_using_checkboxes() throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		dealsPage.clickCheckBoxes();
		Thread.sleep(2000);
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method adds the first
	 * iPhone to the cart after applying the constraints.
	 */
	@When("adds the first listed iPhone to the cart")
	public void adds_the_first_listed_i_phone_to_the_cart() {
		BaseSteps.setImplicitWait(15);
		dealsPage.addFirstIphoneToCart();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method is used to verify
	 * whether the iPhone is added to the cart or not.
	 */
	@Then("the cart should contain the selected iPhone")
	public void the_cart_should_contain_the_selected_i_phone() throws IOException, InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		String status = dealsPage.addedToCartStatus();
		BaseSteps.takeScreenshot("AddedToCartSuccess");
		// ExtentCucumberAdapter.addTestStepScreenCaptureFromPath("./screenshots/AddedToCartSuccess.png");
		assertEquals(status.trim(), "Added to cart");
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method helps to navigate
	 * to the Top Deals section and click it.
	 */
	@When("the user navigates to the {string} section and clicks it")
	public void the_user_navigates_to_the_section_and_clicks_it(String string) {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		homePage.navigateToTopDeals();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method just shows whether
	 * the user is on Top Deals page or not.
	 */
	@Then("the user is on top deals page")
	public void the_user_is_on_top_deals_page() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("User is on Top Deals page...");
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method helps to navigate
	 * to Clearance Sale Section and then click it.
	 */
	@When("the user navigates to clearance sale section and clicks it")
	public void the_user_navigates_to_clearance_sale_section_and_clicks_it() throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		dealsPage.clickClearanceSection();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method helps to sort the
	 * items by Price Low to High.
	 */
	@When("the user sorts the items by Price Low to High")
	public void the_user_sorts_the_items_by_price_low_to_high() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		dealsPage.clickDropDownAndSelectPriceLowtoHigh();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method returns the name
	 * and the price of the cheapest item.
	 */
	@Then("the user finds details of item with lowest price")
	public void the_user_finds_details_of_item_with_lowest_price() throws IOException {
		BaseSteps.setImplicitWait(10);
		dealsPage.getDetailsOfItemWithLowestPrice();
		BaseSteps.takeScreenshot("ItemWithLowestPrice");
		// ExtentCucumberAdapter.addTestStepScreenCaptureFromPath("./screenshots/ItemWithLowestPrice.png");

	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method displays that the
	 * user is on home page.
	 */
	@Given("the user is on the home page")
	public void the_user_is_on_the_home_page() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		System.out.println("User is on home page");
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method helps to scroll till
	 * "Get the latest deals and more" section.
	 */
	@When("the user scrolls to {string}")
	public void the_user_scrolls_to(String string) {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		homePage.goToGetLatestDeals();
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method sends valid email
	 * addresses by fetching it from an Excel sheet and also checks whether the
	 * email is valid or not.
	 */
	@When("the user enters a valid email {string}")
	public void the_user_enters_a_valid_email(String string) throws IOException, InterruptedException {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		String filepath = "C:\\Users\\skiranne\\eclipse-workspace\\SprintProject\\src\\test\\resource\\ExcelData\\data1.xlsx";
		String validEmails[] = homePage.getValidEmailsFromExcel(filepath, 0, 2);
		homePage.testValidEmails(validEmails, BaseSteps.driver);

		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method checks whether user
	 * gets a confirmation message or not.
	 */
	@Then("the user should see a confirmation message")
	public void the_user_should_see_a_confirmation_message() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		WebDriver driver = BaseSteps.driver;
		String actual = driver.findElement(By.xpath("//span[text() = 'Thanks!']")).getText();
		String expected = "Thanks!";
		assertEquals(actual, expected);

		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method sends invalid email
	 * addresses by fetching it from an Excel sheet and also * checks whether the
	 * email is valid or not.
	 */
	@When("the user enters an invalid email {string}")
	public void the_user_enters_an_invalid_email(String string) throws IOException, InterruptedException {
		BaseSteps.setImplicitWait(10);
		String filepath = "C:\\Users\\skiranne\\eclipse-workspace\\SprintProject\\src\\test\\resource\\ExcelData\\data1.xlsx";
		String invalidEmails[] = homePage.getInvalidEmailsFromExcel(filepath, "InvalidEmails", 2);
		homePage.testInvalidEmails(invalidEmails, BaseSteps.driver);
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte 
	 * Motive: This is a redundant method
	 */
	@When("the user clicks the {string} button")
	public void the_user_clicks_the_button(String string) {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte Motive: This method checks whether the
	 * user will get an error message.
	 */
	@Then("the user should see an error message")
	public void the_user_should_see_an_error_message() {
		// Write code here that turns the phrase above into concrete actions
		BaseSteps.setImplicitWait(10);
		WebDriver driver = BaseSteps.driver;
		String actual = driver.findElement(By.xpath("//p[text() = 'Please enter a valid email address.']")).getText();
		String expected = "Please enter a valid email address.";

		assertEquals(actual, expected);
		// throw new io.cucumber.java.PendingException();
	}

	/*
	 * Created by: Shlok Nemade 
	 * Reviewed by: Ravindher Kotte 
	 * Motive: This method helps to quit the
	 * driver.
	 */
	@After
	public void tearDown() {
		if (this.driver != null) {
			this.driver.quit();
		}
	}

}
