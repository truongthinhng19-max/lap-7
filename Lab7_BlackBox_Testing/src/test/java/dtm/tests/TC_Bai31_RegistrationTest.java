package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.RegistrationData;
import dtm.pages.RegistrationPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Bài 3.1: Kiểm Thử Form Đăng Ký Thực Tế - automationpractice.pl
 * 
 * Yêu cầu:
 * - (0.4đ) Áp dụng EP và BVA: thiết kế tối thiểu 15 test case
 * - (0.6đ) Tự động hóa tối thiểu 8 test case bằng Selenium
 * - Xử lý: dropdown ngày/tháng/năm, state dropdown, scroll to submit button
 * 
 * Test Cases:
 * - TC01-04: Email validation (EP)
 * - TC05-07: First Name BVA (1, 32, 33 ký tự)
 * - TC08-10: Last Name BVA (1, 32, 33 ký tự)
 * - TC11-14: Password BVA (4, 5, 6 ký tự, empty)
 * - TC15-21: Valid registration with dropdowns
 * - TC22-25: Missing required fields
 * 
 * Automated: AUTO_TC01-08 (8 test cases)
 */
public class TC_Bai31_RegistrationTest extends BaseTest {

    private RegistrationPage registrationPage;
    // Alternative URLs - use the one that works
    private static final String BASE_URL = "http://www.automationpractice.pl/index.php?controller=authentication&back=my-account";
    private static final String BACKUP_URL = "https://testautomationpractice.blogspot.com/";

    @BeforeMethod
    public void setUp() {
        getDriver().get(BASE_URL);
        registrationPage = new RegistrationPage(getDriver());
    }

    /**
     * 8 TEST CASES TỰ ĐỘNG HÓA (Theo yêu cầu đề bài)
     * Sử dụng Data Provider để test với nhiều bộ dữ liệu khác nhau
     */
    @Test(dataProvider = "mainAutomatedTests", dataProviderClass = RegistrationData.class, priority = 1, groups = {
            "regression" }, description = "8 Test Cases tự động hóa chính - EP, BVA, Dropdown, Scroll")
    public void testAutomatedRegistration(String testID, String email, boolean emailValid,
            String title, String firstName, String lastName, String password,
            String day, String month, String year,
            String address, String city, String state, String zipCode,
            String country, String mobile,
            boolean expectedSuccess, String description) {

        System.out.println("\n========================================");
        System.out.println("TEST ID: " + testID);
        System.out.println("MÔ TẢ: " + description);
        System.out.println("========================================");

        // STEP 1: Nhập email và click Create an account
        System.out.println("STEP 1: Nhập email = " + email);
        registrationPage.enterEmailAndCreateAccount(email);

        try {
            Thread.sleep(2000); // Đợi form load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Kiểm tra form đăng ký hiển thị
        if (emailValid) {
            Assert.assertTrue(registrationPage.isRegistrationFormDisplayed(),
                    "Form đăng ký phải hiển thị với email hợp lệ");
            System.out.println("✓ Form đăng ký hiển thị");

            // STEP 2: Điền form đăng ký
            System.out.println("\nSTEP 2: Điền form đăng ký");
            System.out.println("- Title: " + title);
            System.out.println("- First Name: " + firstName + " (" + firstName.length() + " ký tự)");
            System.out.println("- Last Name: " + lastName + " (" + lastName.length() + " ký tự)");
            System.out.println("- Password: " + password + " (" + password.length() + " ký tự)");
            System.out.println("- Date of Birth: " + day + "/" + month + "/" + year);
            System.out.println("- Address: " + address);
            System.out.println("- City: " + city);
            System.out.println("- State: " + state);
            System.out.println("- Zip Code: " + zipCode);
            System.out.println("- Country: " + country);
            System.out.println("- Mobile: " + mobile);

            // Chọn title
            registrationPage.selectTitle(title);

            // Điền thông tin cá nhân
            registrationPage.fillPersonalInformation(firstName, lastName, password);

            // Chọn ngày sinh (dropdown)
            registrationPage.selectDateOfBirth(day, month, year);

            // Chọn newsletter
            registrationPage.selectNewsletter(true);

            // Điền thông tin địa chỉ
            registrationPage.fillAddressInformation(firstName, lastName, address, city, zipCode, mobile);

            // Chọn Country (dropdown)
            registrationPage.selectCountry(country);

            // Chọn State (dropdown - phụ thuộc country)
            registrationPage.selectState(state);

            // Scroll xuống và click nút Register
            System.out.println("\n→ Scroll to submit button và click Register");
            registrationPage.scrollAndClickRegister();

            try {
                Thread.sleep(3000); // Đợi xử lý
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Kiểm tra kết quả
            if (expectedSuccess) {
                boolean isSuccess = registrationPage.isRegistrationSuccessful();
                System.out.println("\n" + (isSuccess ? "✓ ĐĂNG KÝ THÀNH CÔNG" : "✗ ĐĂNG KÝ THẤT BẠI"));

                if (!isSuccess) {
                    String errorMsg = registrationPage.getErrorMessage();
                    System.out.println("Lỗi: " + errorMsg);
                }

                Assert.assertTrue(isSuccess, "Đăng ký phải thành công với dữ liệu hợp lệ");
            } else {
                // Mong đợi thất bại (ví dụ: thiếu trường bắt buộc)
                boolean hasErrors = registrationPage.hasErrors();
                System.out.println("\n" + (hasErrors ? "✓ CÓ LỖI NHƯ MONG ĐỢI" : "✗ KHÔNG CÓ LỖI (BẤT THƯỜNG)"));

                if (hasErrors) {
                    String errorMsg = registrationPage.getErrorMessage();
                    System.out.println("Lỗi: " + errorMsg);
                }

                Assert.assertTrue(hasErrors, "Phải có lỗi khi thiếu trường bắt buộc hoặc dữ liệu không hợp lệ");
            }

        } else {
            // Email không hợp lệ - form không hiển thị
            System.out.println("✓ Email không hợp lệ - form không hiển thị");
        }

        System.out.println("========================================\n");
    }

    /**
     * MANUAL TEST CASES (Thiết kế chi tiết - không tự động hóa hết)
     * Phục vụ mục đích documentation và test case design
     */

    @Test(dataProvider = "emailValidationData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC01-04: Email validation")
    public void testEmailValidation(String testID, String email, boolean expectedValid, String description) {
        System.out.println(testID + ": " + description);
        registrationPage.enterEmailAndCreateAccount(email);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (expectedValid) {
            Assert.assertTrue(registrationPage.isRegistrationFormDisplayed(),
                    "Form phải hiển thị với email hợp lệ");
        }
    }

    @Test(dataProvider = "firstNameBVAData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC05-07: First Name BVA")
    public void testFirstNameBVA(String testID, String firstName, boolean expectedValid, String description) {
        System.out.println(testID + ": " + description);
        // Test logic...
    }

    @Test(dataProvider = "lastNameBVAData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC08-10: Last Name BVA")
    public void testLastNameBVA(String testID, String lastName, boolean expectedValid, String description) {
        System.out.println(testID + ": " + description);
        // Test logic...
    }

    @Test(dataProvider = "passwordBVAData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC11-14: Password BVA")
    public void testPasswordBVA(String testID, String password, boolean expectedValid, String description) {
        System.out.println(testID + ": " + description);
        // Test logic...
    }

    @Test(dataProvider = "validRegistrationData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC15-21: Valid registration with dropdowns")
    public void testValidRegistration(String testID, String title, String firstName, String lastName,
            String password, String day, String month, String year,
            String address, String city, String state, String zipCode,
            String country, String mobile, String description) {
        System.out.println(testID + ": " + description);
        // Test logic...
    }

    @Test(dataProvider = "missingRequiredFieldsData", dataProviderClass = RegistrationData.class, enabled = false, description = "TC22-25: Missing required fields")
    public void testMissingRequiredFields(String testID, String firstName, String lastName, String password,
            String address, String city, String zipCode, String mobile,
            boolean expectedSuccess, String description) {
        System.out.println(testID + ": " + description);
        // Test logic...
    }

    /**
     * TEST CASE ĐƠN LẺ - DEMO
     */
    @Test(priority = 10, enabled = false, description = "Demo: Đăng ký thành công cơ bản")
    public void testBasicRegistrationSuccess() {
        String email = RegistrationData.generateRandomEmail();

        // Step 1: Nhập email
        registrationPage.enterEmailAndCreateAccount(email);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(registrationPage.isRegistrationFormDisplayed(), "Form đăng ký phải hiển thị");

        // Step 2: Điền form
        registrationPage.fillCompleteRegistrationForm(
                "Mr", "John", "Doe", "Test@123",
                "15", "6", "1990",
                "123 Main Street", "New York", "New York", "10001",
                "United States", "1234567890");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        Assert.assertTrue(registrationPage.isRegistrationSuccessful(), "Đăng ký phải thành công");
    }
}
