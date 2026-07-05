package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.*;
import utils.ConfigReader;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

public class PurchaseJourneySteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutInfoPage checkoutInfoPage;
    private CheckoutOverviewPage overviewPage;
    private CheckoutCompletePage completePage;
    private MenuComponent menuComponent;

    // Stores item names/prices captured from inventory for later verification
    private List<String> addedItemNames;
    private List<String> addedItemPrices;

    @Given("I am on the Sauce Demo login page")
    public void i_am_on_the_sauce_demo_login_page() {
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("base.url"));
        loginPage = new LoginPage(driver);
    }

    @When("I login with valid credentials {string} and {string}")
    public void i_login_with_valid_credentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        inventoryPage = loginPage.clickLogin();
    }

    @Then("I should be redirected to the inventory page")
    public void i_should_be_redirected_to_the_inventory_page() {
        Assert.assertTrue(inventoryPage.isPageDisplayed(), "Inventory page not displayed after login");
    }

    @When("I add the first two available items to the cart")
    public void i_add_the_first_two_available_items_to_the_cart() {
        // Capture names and prices before adding to cart (for later verification)
        addedItemNames = inventoryPage.getFirstNItemNames(2);
        addedItemPrices = inventoryPage.getFirstNItemPrices(2);
        inventoryPage.addFirstNItemsToCart(2);
    }

    @Then("the cart icon should display a badge with count {string}")
    public void the_cart_icon_should_display_a_badge_with_count(String expectedCount) {
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), expectedCount, "Cart badge count mismatch");
    }

    @When("I open the cart")
    public void i_open_the_cart() {
        cartPage = inventoryPage.openCart();
    }

    @Then("the cart should contain exactly {int} items")
    public void the_cart_should_contain_exactly_items(Integer expectedCount) {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.getWindowHandles();
        driver.switchTo().window(driver.getWindowHandle());

        Assert.assertEquals(cartPage.getCartItemCount(), expectedCount.intValue(), "Cart item count mismatch");
    }

    @And("the items should match the previously added names and prices")
    public void the_items_should_match_the_previously_added_names_and_prices() {
        Assert.assertEquals(cartPage.getCartItemNames(), addedItemNames, "Item names in cart do not match");
        Assert.assertEquals(cartPage.getCartItemPrices(), addedItemPrices, "Item prices in cart do not match");
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        checkoutInfoPage = cartPage.proceedToCheckout();
    }

    @And("I fill the checkout form with {string}, {string}, {string}")
    public void i_fill_the_checkout_form(String first, String last, String zip) {
        checkoutInfoPage.fillForm(first, last, zip);
    }

    @And("I continue to the overview")
    public void i_continue_to_the_overview() {
        overviewPage = checkoutInfoPage.continueToOverview();
    }

    @Then("the overview should display the correct two items")
    public void the_overview_should_display_the_correct_two_items() {
        Assert.assertEquals(overviewPage.getOverviewItemCount(), 2, "Overview item count mismatch");
        Assert.assertTrue(overviewPage.itemNamesMatch(addedItemNames), "Overview item names do not match");
    }

    @And("the total price should equal the sum of item prices plus tax")
    public void the_total_price_should_equal_the_sum_of_item_prices_plus_tax() {
        double sumItemPrices = addedItemPrices.stream()
                .map(p -> Double.parseDouble(p.replace("$", "")))
                .reduce(0.0, Double::sum);
        double expectedTotal = sumItemPrices + overviewPage.getTax();
        double actualTotal = overviewPage.getTotal();
        Assert.assertEquals(actualTotal, expectedTotal, 0.01, "Total price is incorrect");
    }

    @When("I finish the checkout")
    public void i_finish_the_checkout() {
        completePage = overviewPage.finishCheckout();
    }

    @Then("a success message {string} should be shown")
    public void a_success_message_should_be_shown(String expectedMessage) {
        Assert.assertEquals(completePage.getSuccessMessage(), expectedMessage, "Success message does not match");
    }

    @When("I logout from the application")
    public void i_logout_from_the_application() {
        menuComponent = new MenuComponent(driver);
        menuComponent.openMenu();
        loginPage = menuComponent.logout();
    }

    @Then("I should be back on the login page")
    public void i_should_be_back_on_the_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),
                "Not redirected to login page after logout");
    }
}