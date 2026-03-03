package dtm.tests;

import dtm.base.BaseTest;
import dtm.pages.CartPage;
import dtm.pages.CheckoutPage;
import dtm.pages.InventoryPage;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Bài 2.3.C: Kiểm tra tính toán tổng tiền
 * - Item total (tổng giá sản phẩm trước thuế)
 * - Tax = 8% của Item total
 * - Total = Item total + Tax
 * 
 * Sử dụng delta = 0.01 để so sánh số thập phân
 */
public class TC_CART_010_KiemTraTongTien extends BaseTest {
    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String USERNAME = "standard_user";
    private static final String PASSWORD = "secret_sauce";
    private static final double DELTA = 0.01; // Sai số cho phép khi so sánh số thập phân

    @Test(priority = 1, groups = { "smoke",
            "regression" }, description = "TC01: Kiểm tra tính toán tổng tiền với 1 sản phẩm")
    public void testCalculateTotalWithOneProduct() {
        // Login
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        // Thêm 1 sản phẩm vào giỏ
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0);
        inventoryPage.clickShoppingCart();

        // Checkout
        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo("John", "Doe", "12345");
        checkoutPage.clickContinue();

        // Lấy giá trị từ trang Overview
        double itemTotal = checkoutPage.getItemTotal();
        double tax = checkoutPage.getTax();
        double total = checkoutPage.getTotal();

        // Tính toán kỳ vọng
        double expectedTax = itemTotal * 0.08; // Tax = 8% của Item total
        double expectedTotal = itemTotal + tax; // Total = Item total + Tax

        // Log thông tin
        System.out.println("========================================");
        System.out.println("KIỂM TRA TÍNH TOÁN TỔNG TIỀN (1 SẢN PHẨM)");
        System.out.println("========================================");
        System.out.println("Item total (thực tế):   $" + String.format("%.2f", itemTotal));
        System.out.println("Tax (thực tế):          $" + String.format("%.2f", tax));
        System.out.println("Tax (kỳ vọng 8%):       $" + String.format("%.2f", expectedTax));
        System.out.println("Total (thực tế):        $" + String.format("%.2f", total));
        System.out.println("Total (kỳ vọng):        $" + String.format("%.2f", expectedTotal));
        System.out.println("Delta cho phép:         $" + DELTA);
        System.out.println("========================================");

        // Assert với delta 0.01
        Assert.assertEquals(tax, expectedTax, DELTA,
                "Tax phải bằng 8% của Item total (sai số cho phép: " + DELTA + ")");

        Assert.assertEquals(total, expectedTotal, DELTA,
                "Total phải bằng Item total + Tax (sai số cho phép: " + DELTA + ")");

        System.out.println("✓ Tính toán CHÍNH XÁC!");
    }

    @Test(priority = 2, description = "Kiểm tra tính toán tổng tiền với 3 sản phẩm khác giá")
    public void testCalculateTotalWithThreeProducts() {
        // Login
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        // Thêm 3 sản phẩm có giá khác nhau
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(0); // Sản phẩm 1
        inventoryPage.addItemToCartByIndex(2); // Sản phẩm 3
        inventoryPage.addItemToCartByIndex(4); // Sản phẩm 5
        inventoryPage.clickShoppingCart();

        // Checkout
        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo("Jane", "Smith", "54321");
        checkoutPage.clickContinue();

        // Lấy giá trị từ trang Overview
        double itemTotal = checkoutPage.getItemTotal();
        double tax = checkoutPage.getTax();
        double total = checkoutPage.getTotal();

        // Tính toán kỳ vọng
        double expectedTax = itemTotal * 0.08;
        double expectedTotal = itemTotal + tax;

        // Log thông tin chi tiết
        System.out.println("========================================");
        System.out.println("KIỂM TRA TÍNH TOÁN TỔNG TIỀN (3 SẢN PHẨM)");
        System.out.println("========================================");
        System.out.println("Item total (thực tế):   $" + String.format("%.2f", itemTotal));
        System.out.println("Tax (thực tế):          $" + String.format("%.2f", tax));
        System.out.println("Tax (kỳ vọng 8%):       $" + String.format("%.2f", expectedTax));
        System.out.println("Chênh lệch Tax:         $" + String.format("%.4f", Math.abs(tax - expectedTax)));
        System.out.println("----------------------------------------");
        System.out.println("Total (thực tế):        $" + String.format("%.2f", total));
        System.out.println("Total (kỳ vọng):        $" + String.format("%.2f", expectedTotal));
        System.out.println("Chênh lệch Total:       $" + String.format("%.4f", Math.abs(total - expectedTotal)));
        System.out.println("Delta cho phép:         $" + DELTA);
        System.out.println("========================================");

        // Assert với delta 0.01
        double taxDiff = Math.abs(tax - expectedTax);
        Assert.assertTrue(taxDiff < DELTA,
                String.format("Tax sai số %.4f vượt quá %.2f. Tax thực tế: %.2f, kỳ vọng: %.2f",
                        taxDiff, DELTA, tax, expectedTax));

        double totalDiff = Math.abs(total - expectedTotal);
        Assert.assertTrue(totalDiff < DELTA,
                String.format("Total sai số %.4f vượt quá %.2f. Total thực tế: %.2f, kỳ vọng: %.2f",
                        totalDiff, DELTA, total, expectedTotal));

        System.out.println("✓ Tính toán CHÍNH XÁC với 3 sản phẩm!");
    }

    @Test(priority = 3, description = "Kiểm tra công thức: Total = Item total + Tax")
    public void testTotalEqualsItemPlusTax() {
        // Login
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        // Thêm 2 sản phẩm
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        inventoryPage.addItemToCartByIndex(1);
        inventoryPage.addItemToCartByIndex(3);
        inventoryPage.clickShoppingCart();

        // Checkout
        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo("Test", "User", "99999");
        checkoutPage.clickContinue();

        // Lấy giá trị
        double itemTotal = checkoutPage.getItemTotal();
        double tax = checkoutPage.getTax();
        double total = checkoutPage.getTotal();

        // Tính toán
        double calculatedTotal = itemTotal + tax;

        System.out.println("========================================");
        System.out.println("KIỂM TRA CÔNG THỨC: Total = Item total + Tax");
        System.out.println("========================================");
        System.out.println("Item total:             $" + String.format("%.2f", itemTotal));
        System.out.println("Tax:                    $" + String.format("%.2f", tax));
        System.out.println("----------------------------------------");
        System.out.println("Total (từ web):         $" + String.format("%.2f", total));
        System.out.println("Total (tính toán):      $" + String.format("%.2f", calculatedTotal));
        System.out.println("Chênh lệch:             $" + String.format("%.4f", Math.abs(total - calculatedTotal)));
        System.out.println("Delta cho phép:         $" + DELTA);
        System.out.println("========================================");

        // Assert
        Assert.assertEquals(total, calculatedTotal, DELTA,
                "Total phải bằng Item total + Tax (sai số < " + DELTA + ")");

        System.out.println("✓ Công thức tính ĐÚNG!");
    }

    @Test(priority = 4, description = "Kiểm tra Tax = 8% của Item total")
    public void testTaxIsEightPercentOfItemTotal() {
        // Login
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.navigate(BASE_URL);
        loginPage.login(USERNAME, PASSWORD);

        // Thêm tất cả 6 sản phẩm
        InventoryPage inventoryPage = new InventoryPage(getDriver());
        for (int i = 0; i < 6; i++) {
            inventoryPage.addItemToCartByIndex(i);
        }
        inventoryPage.clickShoppingCart();

        // Checkout
        CartPage cartPage = new CartPage(getDriver());
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver());
        checkoutPage.fillCheckoutInfo("Max", "Items", "00000");
        checkoutPage.clickContinue();

        // Lấy giá trị
        double itemTotal = checkoutPage.getItemTotal();
        double tax = checkoutPage.getTax();

        // Tính Tax kỳ vọng
        double expectedTax = itemTotal * 0.08;
        double taxPercentage = (tax / itemTotal) * 100;

        System.out.println("========================================");
        System.out.println("KIỂM TRA TAX = 8% CỦA ITEM TOTAL");
        System.out.println("========================================");
        System.out.println("Item total:             $" + String.format("%.2f", itemTotal));
        System.out.println("Tax (thực tế):          $" + String.format("%.2f", tax));
        System.out.println("Tax (kỳ vọng 8%):       $" + String.format("%.2f", expectedTax));
        System.out.println("----------------------------------------");
        System.out.println("Tỷ lệ Tax thực tế:      " + String.format("%.4f", taxPercentage) + "%");
        System.out.println("Chênh lệch:             $" + String.format("%.4f", Math.abs(tax - expectedTax)));
        System.out.println("Delta cho phép:         $" + DELTA);
        System.out.println("========================================");

        // Assert
        Assert.assertEquals(tax, expectedTax, DELTA,
                "Tax phải bằng 8% của Item total (sai số < " + DELTA + ")");

        // Kiểm tra tỷ lệ % gần 8%
        Assert.assertTrue(Math.abs(taxPercentage - 8.0) < 0.01,
                "Tỷ lệ Tax phải gần 8%");

        System.out.println("✓ Tax = 8% CHÍNH XÁC!");
    }
}
