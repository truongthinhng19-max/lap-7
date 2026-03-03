package dtm.data;

import org.testng.annotations.DataProvider;
import java.util.Random;

/**
 * Data Provider cho Bài 3.1 - Kiểm thử Form Đăng Ký
 * Áp dụng Equivalence Partitioning (EP) và Boundary Value Analysis (BVA)
 * Thiết kế 15+ test cases
 */
public class RegistrationData {

    private static Random random = new Random();

    /**
     * Tạo email ngẫu nhiên để tránh trùng lặp
     */
    public static String generateRandomEmail() {
        return "testuser" + System.currentTimeMillis() + random.nextInt(10000) + "@example.com";
    }

    /**
     * Data Provider cho Step 1: Email validation
     * TC01-TC04: Kiểm tra email hợp lệ/không hợp lệ
     */
    @DataProvider(name = "emailValidationData")
    public static Object[][] emailValidationData() {
        return new Object[][] {
                // {testID, email, expectedValid, description}
                { "TC01", generateRandomEmail(), true, "Email hợp lệ - format đúng" },
                { "TC02", "invalid-email", false, "Email không hợp lệ - thiếu @" },
                { "TC03", "test@", false, "Email không hợp lệ - thiếu domain" },
                { "TC04", "", false, "Email rỗng" }
        };
    }

    /**
     * Data Provider cho First Name - BVA
     * TC05-TC07: Biên dưới, giá trị hợp lệ, biên trên (max 32 ký tự)
     */
    @DataProvider(name = "firstNameBVAData")
    public static Object[][] firstNameBVAData() {
        String chars31 = "A".repeat(31); // Hợp lệ
        String chars32 = "A".repeat(32); // Biên trên - hợp lệ
        String chars33 = "A".repeat(33); // Vượt biên

        return new Object[][] {
                // {testID, firstName, expectedValid, description}
                { "TC05", "A", true, "First Name - 1 ký tự (biên dưới)" },
                { "TC06", chars32, true, "First Name - 32 ký tự (biên trên hợp lệ)" },
                { "TC07", chars33, false, "First Name - 33 ký tự (vượt biên)" }
        };
    }

    /**
     * Data Provider cho Last Name - BVA
     * TC08-TC10: Tương tự First Name
     */
    @DataProvider(name = "lastNameBVAData")
    public static Object[][] lastNameBVAData() {
        String chars31 = "B".repeat(31);
        String chars32 = "B".repeat(32);
        String chars33 = "B".repeat(33);

        return new Object[][] {
                { "TC08", "B", true, "Last Name - 1 ký tự (biên dưới)" },
                { "TC09", chars32, true, "Last Name - 32 ký tự (biên trên hợp lệ)" },
                { "TC10", chars33, false, "Last Name - 33 ký tự (vượt biên)" }
        };
    }

    /**
     * Data Provider cho Password - BVA
     * TC11-TC14: Biên dưới (min 5 ký tự)
     */
    @DataProvider(name = "passwordBVAData")
    public static Object[][] passwordBVAData() {
        return new Object[][] {
                { "TC11", "1234", false, "Password - 4 ký tự (dưới biên)" },
                { "TC12", "12345", true, "Password - 5 ký tự (biên dưới hợp lệ)" },
                { "TC13", "123456", true, "Password - 6 ký tự (trên biên)" },
                { "TC14", "", false, "Password - rỗng" }
        };
    }

    /**
     * Data Provider cho đăng ký thành công với dữ liệu hợp lệ
     * TC15-TC20: Các kịch bản đăng ký thành công
     */
    @DataProvider(name = "validRegistrationData")
    public static Object[][] validRegistrationData() {
        return new Object[][] {
                // {testID, title, firstName, lastName, password, day, month, year, address,
                // city, state, zipCode, country, mobile, description}
                {
                        "TC15", "Mr", "John", "Doe", "Test@123", "15", "6", "1990",
                        "123 Main Street", "New York", "New York", "10001", "United States", "1234567890",
                        "Đăng ký thành công với đầy đủ thông tin hợp lệ"
                },
                {
                        "TC16", "Mrs", "Jane", "Smith", "Pass123", "20", "12", "1985",
                        "456 Oak Avenue", "Los Angeles", "California", "90001", "United States", "9876543210",
                        "Đăng ký với title Mrs"
                },
                {
                        "TC17", "Mr", "A", "B", "12345", "1", "1", "2000",
                        "789 Pine Road", "Chicago", "Illinois", "60601", "United States", "5555555555",
                        "Đăng ký với first/last name ở biên dưới"
                },
                {
                        "TC18", "Mrs", "AAAAAAAAAABBBBBBBBBBCCCCCCCCCC12", "ZZZZZZZZZZYYYYYYYYYYXXXXXXXXXX12",
                        "ValidPass99", "31", "12", "1970",
                        "Long Address Street 999", "Miami", "Florida", "33101", "United States", "3051234567",
                        "Đăng ký với first/last name 32 ký tự (biên trên)"
                }
        };
    }

    /**
     * Data Provider cho dropdown testing
     * TC19-TC21: Kiểm tra dropdown date, state, country
     */
    @DataProvider(name = "dropdownTestData")
    public static Object[][] dropdownTestData() {
        return new Object[][] {
                {
                        "TC19", "Mr", "Test", "User", "test123", "29", "2", "2000",
                        "Test Address", "Boston", "Massachusetts", "02101", "United States", "6175551234",
                        "Kiểm tra dropdown ngày tháng năm - 29/2/2000 (năm nhuận)"
                },
                {
                        "TC20", "Mrs", "Alice", "Wonder", "alice123", "31", "1", "1995",
                        "Wonder Street 1", "Seattle", "Washington", "98101", "United States", "2065551234",
                        "Kiểm tra dropdown - ngày cuối tháng 31/1"
                },
                {
                        "TC21", "Mr", "Bob", "Builder", "build123", "15", "7", "1988",
                        "Builder Avenue 5", "Austin", "Texas", "73301", "United States", "5125551234",
                        "Kiểm tra state dropdown - Texas"
                }
        };
    }

    /**
     * Data Provider cho các trường bắt buộc bị bỏ trống
     * TC22-TC25: Missing required fields
     */
    @DataProvider(name = "missingRequiredFieldsData")
    public static Object[][] missingRequiredFieldsData() {
        return new Object[][] {
                // {testID, firstName, lastName, password, address, city, zipCode, mobile,
                // expectedSuccess, description}
                { "TC22", "", "Doe", "test123", "123 St", "City", "12345", "1234567890", false,
                        "Thiếu First Name (bắt buộc)" },
                { "TC23", "John", "", "test123", "123 St", "City", "12345", "1234567890", false,
                        "Thiếu Last Name (bắt buộc)" },
                { "TC24", "John", "Doe", "", "123 St", "City", "12345", "1234567890", false,
                        "Thiếu Password (bắt buộc)" },
                { "TC25", "John", "Doe", "test123", "", "City", "12345", "1234567890", false,
                        "Thiếu Address (bắt buộc)" }
        };
    }

    /**
     * Data Provider cho 8 test cases tự động hóa chính (theo yêu cầu đề bài)
     * Bao gồm: EP, BVA, dropdown, scroll to submit
     */
    @DataProvider(name = "mainAutomatedTests")
    public static Object[][] mainAutomatedTests() {
        String chars32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456"; // 32 chars

        return new Object[][] {
                // Test 1: Email hợp lệ - Step 1 thành công
                {
                        "AUTO_TC01", generateRandomEmail(), true, "Mr", "John", "Doe", "test123",
                        "15", "6", "1990", "123 Main St", "New York", "New York", "10001",
                        "United States", "1234567890", true, "Đăng ký thành công với dữ liệu hợp lệ"
                },

                // Test 2: First Name = 32 ký tự (BVA - biên trên)
                {
                        "AUTO_TC02", generateRandomEmail(), true, "Mr", chars32, "Smith", "pass123",
                        "20", "8", "1985", "456 Oak Ave", "Los Angeles", "California", "90001",
                        "United States", "9876543210", true, "First Name 32 ký tự (BVA biên trên)"
                },

                // Test 3: Last Name = 32 ký tự (BVA - biên trên)
                {
                        "AUTO_TC03", generateRandomEmail(), true, "Mrs", "Jane", chars32, "pass456",
                        "10", "3", "1992", "789 Pine Rd", "Chicago", "Illinois", "60601",
                        "United States", "5555555555", true, "Last Name 32 ký tự (BVA biên trên)"
                },

                // Test 4: Password = 5 ký tự (BVA - biên dưới)
                {
                        "AUTO_TC04", generateRandomEmail(), true, "Mr", "Mike", "Johnson", "12345",
                        "25", "11", "1988", "321 Elm St", "Houston", "Texas", "77001",
                        "United States", "7135551234", true, "Password 5 ký tự (BVA biên dưới)"
                },

                // Test 5: Dropdown ngày tháng năm - 29/2/2000 (năm nhuận)
                {
                        "AUTO_TC05", generateRandomEmail(), true, "Mrs", "Alice", "Wonder", "alice123",
                        "29", "2", "2000", "Wonder St 1", "Boston", "Massachusetts", "02101",
                        "United States", "6175551234", true, "Dropdown date - 29/2/2000 (năm nhuận)"
                },

                // Test 6: State dropdown - Washington
                {
                        "AUTO_TC06", generateRandomEmail(), true, "Mr", "Bob", "Builder", "build123",
                        "31", "12", "1975", "Builder Ave 5", "Seattle", "Washington", "98101",
                        "United States", "2065551234", true, "State dropdown - Washington"
                },

                // Test 7: Scroll to submit - Arizona
                {
                        "AUTO_TC07", generateRandomEmail(), true, "Mrs", "Carol", "Davis", "carol123",
                        "1", "1", "1995", "Davis Lane 10", "Phoenix", "Arizona", "85001",
                        "United States", "6025551234", true, "Scroll to submit button - Arizona"
                },

                // Test 8: Miss required field - Empty First Name (EP - Invalid)
                {
                        "AUTO_TC08", generateRandomEmail(), true, "Mr", "", "Wilson", "wilson123",
                        "15", "7", "1990", "Wilson Rd 20", "Denver", "Colorado", "80201",
                        "United States", "3035551234", false, "Thiếu First Name (trường bắt buộc)"
                }
        };
    }
}
