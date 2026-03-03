package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.MasterDataProvider;
import dtm.pages.CartPage;
import dtm.pages.CheckoutPage;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_CheckoutTest extends BaseTest {
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    @BeforeMethod
    public void loginAndAddItemToCart() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.clickShoppingCart();

        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();
    }

    @Test(dataProvider = "checkoutData", dataProviderClass = MasterDataProvider.class, groups = { "smoke",
            "regression" })
    public void testCheckoutWithValidData(String firstName, String lastName, String postalCode) {
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo(firstName, lastName, postalCode);
        checkoutPage.clickContinue();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("checkout-step-two"),
                "Should navigate to checkout overview page");

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isCheckoutComplete(),
                "Checkout should complete successfully");
    }

    @Test(dataProvider = "invalidCheckoutData", dataProviderClass = MasterDataProvider.class)
    public void testCheckoutWithInvalidData(String firstName, String lastName,
            String postalCode, String expectedError) {
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());

        if (!firstName.isEmpty())
            checkoutPage.enterFirstName(firstName);
        if (!lastName.isEmpty())
            checkoutPage.enterLastName(lastName);
        if (!postalCode.isEmpty())
            checkoutPage.enterPostalCode(postalCode);

        checkoutPage.clickContinue();

        String errorMessage = checkoutPage.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("required") || !errorMessage.isEmpty(),
                "Error message should be displayed for missing required fields");
    }

    @Test
    public void testCheckoutCancel() {
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.clickCancel();

        Assert.assertTrue(getDriver().getCurrentUrl().contains("cart"),
                "Should return to cart page when cancel is clicked");
    }

    @Test
    public void testCompleteCheckoutFlow() {
        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo("Test", "User", "12345");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        String completeMessage = checkoutPage.getCompleteHeader();
        Assert.assertTrue(completeMessage.contains("Thank you") ||
                completeMessage.contains("complete"),
                "Checkout completion message should be displayed");
    }
}
