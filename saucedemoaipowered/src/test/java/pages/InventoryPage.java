package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePage {

    @FindBy(css = ".inventory_item")
    private List<WebElement> inventoryItems;

    @FindBy(css = ".btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "title")
    private WebElement pageTitle;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageDisplayed() {
        return pageTitle.getText().equals("Products");
    }

    public void addFirstNItemsToCart(int n) {
        for (int i = 0; i < n; i++) {
            addToCartButtons.get(i).click();
        }
    }

    public List<String> getFirstNItemNames(int n) {
        List<String> names = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            WebElement nameElement = inventoryItems.get(i).findElement(org.openqa.selenium.By.className("inventory_item_name"));
            names.add(nameElement.getText());
        }
        return names;
    }

    public List<String> getFirstNItemPrices(int n) {
        List<String> prices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            WebElement priceElement = inventoryItems.get(i).findElement(org.openqa.selenium.By.className("inventory_item_price"));
            prices.add(priceElement.getText());
        }
        return prices;
    }

    public String getCartBadgeCount() {
        wait.until(ExpectedConditions.visibilityOf(cartBadge));
        return cartBadge.getText();
    }

    public CartPage openCart() {
        cartIcon.click();
        return new CartPage(driver);
    }
}