package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage {
    private WebDriver driver;

    // Locators
    private By cartItems = By.className("cart_item");
    private By itemName = By.className("inventory_item_name");
    private By removeButton = By.cssSelector("button[id^='remove']");
    private By checkoutButton = By.id("checkout");
    private By continueShoppingButton = By.id("continue-shopping");
    private By cartQuantity = By.className("cart_quantity");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getCartItemCount() {
        return driver.findElements(cartItems).size();
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    public void removeItem(String itemName) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            if (item.findElement(this.itemName).getText().equals(itemName)) {
                item.findElement(removeButton).click();
                break;
            }
        }
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

    public boolean isItemInCart(String itemName) {
        List<WebElement> items = driver.findElements(cartItems);
        for (WebElement item : items) {
            if (item.findElement(this.itemName).getText().equals(itemName)) {
                return true;
            }
        }
        return false;
    }
}
