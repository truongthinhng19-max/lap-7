package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    // Locators
    private By inventoryItems = By.className("inventory_item");
    private By itemName = By.className("inventory_item_name");
    private By itemPrice = By.className("inventory_item_price");
    private By addToCartButton = By.cssSelector("button[id^='add-to-cart']");
    private By removeButton = By.cssSelector("button[id^='remove']");
    private By shoppingCartBadge = By.className("shopping_cart_badge");
    private By shoppingCartLink = By.className("shopping_cart_link");
    private By sortDropdown = By.className("product_sort_container");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addItemToCart(String itemName) {
        List<WebElement> items = driver.findElements(inventoryItems);
        for (WebElement item : items) {
            if (item.findElement(this.itemName).getText().equals(itemName)) {
                item.findElement(addToCartButton).click();
                break;
            }
        }
    }

    public void addItemToCartByIndex(int index) {
        List<WebElement> addButtons = driver.findElements(addToCartButton);
        if (index < addButtons.size()) {
            addButtons.get(index).click();
        }
    }

    public String getCartItemCount() {
        try {
            return driver.findElement(shoppingCartBadge).getText();
        } catch (Exception e) {
            return "0";
        }
    }

    public void clickShoppingCart() {
        driver.findElement(shoppingCartLink).click();
    }

    public int getInventoryItemCount() {
        return driver.findElements(inventoryItems).size();
    }

    /**
     * Sort sản phẩm theo tiêu chí
     * 
     * @param option: "az" | "za" | "lohi" | "hilo"
     */
    public void sortProducts(String option) {
        Select select = new Select(driver.findElement(sortDropdown));
        switch (option.toLowerCase()) {
            case "az":
                select.selectByValue("az");
                break;
            case "za":
                select.selectByValue("za");
                break;
            case "lohi":
                select.selectByValue("lohi");
                break;
            case "hilo":
                select.selectByValue("hilo");
                break;
        }
    }

    /**
     * Lấy danh sách tên sản phẩm
     */
    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> nameElements = driver.findElements(itemName);
        for (WebElement element : nameElements) {
            names.add(element.getText());
        }
        return names;
    }

    /**
     * Lấy danh sách giá sản phẩm
     */
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> priceElements = driver.findElements(itemPrice);
        for (WebElement element : priceElements) {
            String priceText = element.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }
}
