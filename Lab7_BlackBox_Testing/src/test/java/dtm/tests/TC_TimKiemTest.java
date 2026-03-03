package dtm.tests;

import dtm.base.BaseTest;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_TimKiemTest extends BaseTest {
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
    public void testInventoryPageLoads() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        int itemCount = inventoryPage.getInventoryItemCount();

        Assert.assertTrue(itemCount > 0,
                "Inventory page should display products");
    }

    @Test(groups = { "regression" })
    public void testAllProductsDisplayed() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        int itemCount = inventoryPage.getInventoryItemCount();

        Assert.assertEquals(itemCount, 6,
                "Inventory page should display 6 products");
    }

    @Test
    public void testProductSearchFunctionality() {
        // Note: Saucedemo doesn't have a search feature,
        // so this test verifies product display instead
        InventoryPage inventoryPage = new InventoryPage(getDriver());

        Assert.assertTrue(getDriver().getCurrentUrl().contains("inventory"),
                "Should be on inventory page");
        Assert.assertTrue(inventoryPage.getInventoryItemCount() > 0,
                "Products should be visible");
    }
}
