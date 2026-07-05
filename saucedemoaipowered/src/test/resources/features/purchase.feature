Feature: Standard user purchase journey
  As a registered customer
  I want to buy items from the sauce demo shop
  So that I can complete my order successfully

  Background:
    Given I am on the Sauce Demo login page

  @smoke @purchase
  Scenario: Complete purchase of two items and verify order success
    When I login with valid credentials "standard_user" and "secret_sauce"
    Then I should be redirected to the inventory page

    When I add the first two available items to the cart
    Then the cart icon should display a badge with count "2"

    When I open the cart
    Then the cart should contain exactly 2 items
    And the items should match the previously added names and prices

    When I proceed to checkout
    And I fill the checkout form with "John", "Doe", "12345"
    And I continue to the overview
    Then the overview should display the correct two items
    And the total price should equal the sum of item prices plus tax

    When I finish the checkout
    Then a success message "THANK YOU FOR YOUR ORDER" should be shown

    When I logout from the application
    Then I should be back on the login page