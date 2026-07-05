package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(css = ".cart_item")
    private List<WebElement> overviewItems;

    @FindBy(className = "summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;

    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;

    @FindBy(id = "finish")
    private WebElement finishButton;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public int getOverviewItemCount() {
        return overviewItems.size();
    }

    public boolean itemNamesMatch(List<String> expectedNames) {
        for (int i = 0; i < expectedNames.size(); i++) {
            String actual = overviewItems.get(i).findElement(By.className("inventory_item_name")).getText();
            if (!actual.equals(expectedNames.get(i))) return false;
        }
        return true;
    }

    public double getSubtotal() {
        return extractPrice(subtotalLabel.getText());
    }

    public double getTax() {
        return extractPrice(taxLabel.getText());
    }

    public double getTotal() {
        return extractPrice(totalLabel.getText());
    }

    private double extractPrice(String text) {
        return Double.parseDouble(text.replaceAll("[^0-9.]", ""));
    }

    public CheckoutCompletePage finishCheckout() {
        finishButton.click();
        return new CheckoutCompletePage(driver);
    }
}