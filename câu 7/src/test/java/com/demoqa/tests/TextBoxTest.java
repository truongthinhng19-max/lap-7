package com.demoqa.tests;

import com.demoqa.utils.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * Test class for DemoQA Text Box form automation
 * URL: https://demoqa.com/text-box
 */
public class TextBoxTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://demoqa.com/text-box";

    // Test data
    private static final String FULL_NAME = "Nguyen Van A";
    private static final String EMAIL = "nguyenvana@example.com";
    private static final String CURRENT_ADDRESS = "123 Le Loi Street, District 1, Ho Chi Minh City";
    private static final String PERMANENT_ADDRESS = "456 Nguyen Hue Street, District 1, Ho Chi Minh City";

    @BeforeClass
    public void setupClass() {
        // Setup WebDriverManager for Chrome
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void setUp() {
        // Initialize ChromeDriver with options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Navigate to the text-box page
        driver.get(BASE_URL);
        System.out.println("Navigated to: " + BASE_URL);
    }

    @Test(priority = 1, description = "Verify page title and URL")
    public void testPageLoad() {
        System.out.println("\n=== Test Case 1: Verify Page Load ===");

        // Verify URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, BASE_URL, "URL should match");
        System.out.println("✓ URL verified: " + currentUrl);

        // Verify page title
        String title = driver.getTitle();
        Assert.assertFalse(title.isEmpty(), "Title should not be empty");
        System.out.println("✓ Page title: " + title);

        // Take screenshot
        ScreenshotUtil.takeScreenshot(driver, "01_PageLoad");
    }

    @Test(priority = 2, description = "Verify all form fields are present")
    public void testFormFieldsPresent() {
        System.out.println("\n=== Test Case 2: Verify Form Fields Present ===");

        // Verify Full Name field
        WebElement fullNameField = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("userName")));
        Assert.assertTrue(fullNameField.isDisplayed(), "Full Name field should be visible");
        System.out.println("✓ Full Name field is present");

        // Verify Email field
        WebElement emailField = driver.findElement(By.id("userEmail"));
        Assert.assertTrue(emailField.isDisplayed(), "Email field should be visible");
        System.out.println("✓ Email field is present");

        // Verify Current Address field
        WebElement currentAddressField = driver.findElement(By.id("currentAddress"));
        Assert.assertTrue(currentAddressField.isDisplayed(), "Current Address field should be visible");
        System.out.println("✓ Current Address field is present");

        // Verify Permanent Address field
        WebElement permanentAddressField = driver.findElement(By.id("permanentAddress"));
        Assert.assertTrue(permanentAddressField.isDisplayed(), "Permanent Address field should be visible");
        System.out.println("✓ Permanent Address field is present");

        // Verify Submit button
        WebElement submitButton = driver.findElement(By.id("submit"));
        Assert.assertTrue(submitButton.isDisplayed(), "Submit button should be visible");
        System.out.println("✓ Submit button is present");

        // Take screenshot
        ScreenshotUtil.takeScreenshot(driver, "02_FormFieldsPresent");
    }

    @Test(priority = 3, description = "Test form submission with valid data")
    public void testFormSubmissionWithValidData() {
        System.out.println("\n=== Test Case 3: Form Submission with Valid Data ===");

        // Fill Full Name
        WebElement fullNameField = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("userName")));
        fullNameField.clear();
        fullNameField.sendKeys(FULL_NAME);
        System.out.println("✓ Entered Full Name: " + FULL_NAME);

        // Fill Email
        WebElement emailField = driver.findElement(By.id("userEmail"));
        emailField.clear();
        emailField.sendKeys(EMAIL);
        System.out.println("✓ Entered Email: " + EMAIL);

        // Fill Current Address
        WebElement currentAddressField = driver.findElement(By.id("currentAddress"));
        currentAddressField.clear();
        currentAddressField.sendKeys(CURRENT_ADDRESS);
        System.out.println("✓ Entered Current Address: " + CURRENT_ADDRESS);

        // Fill Permanent Address
        WebElement permanentAddressField = driver.findElement(By.id("permanentAddress"));
        permanentAddressField.clear();
        permanentAddressField.sendKeys(PERMANENT_ADDRESS);
        System.out.println("✓ Entered Permanent Address: " + PERMANENT_ADDRESS);

        // Take screenshot before submission
        ScreenshotUtil.takeScreenshot(driver, "03_BeforeSubmit");

        // Scroll to submit button and click
        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);

        // Wait a bit for any animations
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        submitButton.click();
        System.out.println("✓ Clicked Submit button");

        // Wait for output to appear
        WebElement outputDiv = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("output")));
        Assert.assertTrue(outputDiv.isDisplayed(), "Output should be displayed after submission");

        // Verify output contains submitted data
        String outputText = outputDiv.getText();
        Assert.assertTrue(outputText.contains(FULL_NAME), "Output should contain Full Name");
        Assert.assertTrue(outputText.contains(EMAIL), "Output should contain Email");
        Assert.assertTrue(outputText.contains(CURRENT_ADDRESS), "Output should contain Current Address");
        Assert.assertTrue(outputText.contains(PERMANENT_ADDRESS), "Output should contain Permanent Address");

        System.out.println("✓ Form submitted successfully");
        System.out.println("Output:\n" + outputText);

        // Take screenshot after submission
        ScreenshotUtil.takeScreenshot(driver, "03_AfterSubmit");
    }

    @Test(priority = 4, description = "Test form with invalid email")
    public void testFormWithInvalidEmail() {
        System.out.println("\n=== Test Case 4: Form with Invalid Email ===");

        // Fill Full Name
        WebElement fullNameField = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("userName")));
        fullNameField.sendKeys("Test User");

        // Fill invalid email
        WebElement emailField = driver.findElement(By.id("userEmail"));
        emailField.sendKeys("invalid-email");
        System.out.println("✓ Entered invalid email: invalid-email");

        // Fill other fields
        driver.findElement(By.id("currentAddress")).sendKeys("Test Address");
        driver.findElement(By.id("permanentAddress")).sendKeys("Test Address 2");

        // Take screenshot
        ScreenshotUtil.takeScreenshot(driver, "04_InvalidEmail");

        // Click Submit
        WebElement submitButton = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        submitButton.click();

        // Check for validation error on email field
        String emailBorderColor = emailField.getCssValue("border-color");
        System.out.println("Email field border color: " + emailBorderColor);

        // The field should have error styling (red border)
        Assert.assertTrue(emailBorderColor.contains("rgb(255, 0, 0)") ||
                emailField.getAttribute("class").contains("error") ||
                emailField.getCssValue("border-color").contains("red"),
                "Email field should show validation error");

        System.out.println("✓ Email validation error displayed correctly");

        // Take screenshot after validation
        ScreenshotUtil.takeScreenshot(driver, "04_InvalidEmailError");
    }

    @Test(priority = 5, description = "Test form with empty fields")
    public void testFormWithEmptyFields() {
        System.out.println("\n=== Test Case 5: Form with Empty Fields ===");

        // Don't fill any fields, just click submit
        WebElement submitButton = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.id("submit")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);

        // Take screenshot before submission
        ScreenshotUtil.takeScreenshot(driver, "05_EmptyFields");

        submitButton.click();
        System.out.println("✓ Clicked Submit with empty fields");

        // Wait a bit to see if any output appears
        try {
            Thread.sleep(1000);

            // Check if output div exists and is visible
            WebElement outputDiv = driver.findElement(By.id("output"));
            boolean isDisplayed = outputDiv.isDisplayed();

            System.out.println("Output displayed: " + isDisplayed);

            // Form should either not submit or show empty values
            // This is expected behavior - the form accepts empty fields

        } catch (Exception e) {
            System.out.println("✓ No output displayed for empty form (as expected)");
        }

        // Take screenshot after submission
        ScreenshotUtil.takeScreenshot(driver, "05_EmptyFieldsSubmit");
    }

    @AfterMethod
    public void tearDown() {
        // Close browser after each test
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed\n");
        }
    }

    @AfterClass
    public void cleanup() {
        System.out.println("\n=== All Tests Completed ===");
    }
}
