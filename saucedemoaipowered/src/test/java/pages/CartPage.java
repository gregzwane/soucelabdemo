package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement item : cartItems) {
            names.add(item.findElement(By.className("inventory_item_name")).getText());
        }
        return names;
    }

    public List<String> getCartItemPrices() {
        List<String> prices = new ArrayList<>();
        for (WebElement item : cartItems) {
            prices.add(item.findElement(By.className("inventory_item_price")).getText());
        }
        return prices;
    }

    public CheckoutInfoPage proceedToCheckout() {
        checkoutButton.click();
        CheckoutInfoPage checkoutInfoPage = new CheckoutInfoPage(driver);
        return checkoutInfoPage;
    }
}