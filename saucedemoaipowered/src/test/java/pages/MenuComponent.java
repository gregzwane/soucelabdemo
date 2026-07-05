package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MenuComponent extends BasePage {

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    public void openMenu() {
        menuButton.click();
    }

    public LoginPage logout() {
        wait.until(d -> logoutLink.isDisplayed());
        logoutLink.click();
        return new LoginPage(driver);
    }
}