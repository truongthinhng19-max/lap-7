package dtm.tests;

import dtm.base.BaseTest;
import dtm.pages.CartPage;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_GioHangTest extends BaseTest {
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);
    }

    @Test(groups = { "smoke", "regression" })
    public void testAddItemToCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);

        Assert.assertEquals(inventoryPage.getCartItemCount(), "1",
                "Cart should contain 1 item");
    }

    @Test(groups = { "regression" })
    public void testAddMultipleItemsToCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.addItemToCartByIndex(1);
        inventoryPage.addItemToCartByIndex(2);

        Assert.assertEquals(inventoryPage.getCartItemCount(), "3",
                "Cart should contain 3 items");
    }

    @Test
    public void testRemoveItemFromCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.addItemToCartByIndex(1);
        inventoryPage.clickShoppingCart();

        CartPage cartPage = new CartPage(getDriver());
        int initialCount = cartPage.getCartItemCount();

        if (initialCount > 0 && !cartPage.getCartItems().isEmpty()) {
            String itemName = cartPage.getCartItems().get(0)
                    .findElement(org.openqa.selenium.By.className("inventory_item_name"))
                    .getText();
            cartPage.removeItem(itemName);

            Assert.assertEquals(cartPage.getCartItemCount(), initialCount - 1,
                    "Cart item count should decrease by 1");
        }
    }

    @Test
    public void testViewCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.clickShoppingCart();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("cart"),
                "Should navigate to cart page");
    }
}
