Feature: Best Buy fuctionality check

  Background:
    Given the user opens the browser
    And the user navigates to "https://www.bestbuy.com/"
	
  @AddingIphneToCart	
  @positive
  Scenario: Successfully adding an iPhone to the cart
    When the user clicks on "Top Deals"
    Then the Top Deals page should be displayed
    When the user selects "Apple" from the Top Deals section
    Then the Apple Deals page should be displayed
    When the user clicks on "iPhone"
    And selects preferences using checkboxes
    And adds the first listed iPhone to the cart
    Then the cart should contain the selected iPhone
    
  @FinfingItemWithLowestPrice
  @positive
  Scenario: Find lowest priced item in clearance sale
    When the user navigates to the "Top Deals" section and clicks it
    Then the user is on top deals page
    When the user navigates to clearance sale section and clicks it
    And the user sorts the items by Price Low to High
    Then the user finds details of item with lowest price

    @GettingLatesetDealsForValidEmail
    @positive
  Scenario Outline: User enters a valid email address to receive deal updates
    Given the user is on the home page
    When the user scrolls to "Get the latest deals and more."
    And the user enters a valid email "<valid_email>"
    And the user clicks the "Sign Up" button
    Then the user should see a confirmation message

    Examples:
      | valid_email       |
      | <read from Excel> |

  @GettingLatestDealsForInvalidEmail
  @negative
  Scenario Outline: User enters an invalid email address and checks the response
    Given the user is on the home page
    When the user scrolls to "Get the latest deals and more."
    And the user enters an invalid email "<invalid_email>"
    And the user clicks the "Sign Up" button
    Then the user should see an error message

    Examples:
      | invalid_email     |
      | <read from Excel> |