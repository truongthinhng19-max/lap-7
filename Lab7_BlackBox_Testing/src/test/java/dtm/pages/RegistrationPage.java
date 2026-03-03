package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object cho trang đăng ký tài khoản - automationpractice.pl
 * Bài 3.1: Kiểm thử Form Đăng Ký Thực Tế
 */
public class RegistrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // STEP 1: Email locators
    private By emailCreateInput = By.id("email_create");
    private By createAccountButton = By.id("SubmitCreate");
    private By createAccountError = By.id("create_account_error");

    // STEP 2: Personal Information
    private By titleMr = By.id("id_gender1");
    private By titleMrs = By.id("id_gender2");
    private By firstNameInput = By.id("customer_firstname");
    private By lastNameInput = By.id("customer_lastname");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("passwd");

    // Date of Birth
    private By dayDropdown = By.id("days");
    private By monthDropdown = By.id("months");
    private By yearDropdown = By.id("years");

    // Newsletter & Special offers
    private By newsletterCheckbox = By.id("newsletter");
    private By specialOffersCheckbox = By.id("optin");

    // Address Information
    private By addressFirstName = By.id("firstname");
    private By addressLastName = By.id("lastname");
    private By addressInput = By.id("address1");
    private By cityInput = By.id("city");
    private By stateDropdown = By.id("id_state");
    private By zipCodeInput = By.id("postcode");
    private By countryDropdown = By.id("id_country");
    private By mobilePhoneInput = By.id("phone_mobile");

    // Submit button
    private By registerButton = By.id("submitAccount");

    // Error messages
    private By errorMessages = By.cssSelector(".alert.alert-danger");
    private By firstNameError = By.cssSelector("#firstname + .error");
    private By lastNameError = By.cssSelector("#lastname + .error");
    private By passwordError = By.cssSelector("#passwd + .error");

    // Success message
    private By myAccountHeading = By.cssSelector("h1.page-heading");
    private By accountCreatedMessage = By.cssSelector(".info-account");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * STEP 1: Nhập email và click Create an account
     */
    public void enterEmailAndCreateAccount(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailCreateInput));
        driver.findElement(emailCreateInput).clear();
        driver.findElement(emailCreateInput).sendKeys(email);
        driver.findElement(createAccountButton).click();
    }

    /**
     * Kiểm tra form đăng ký hiển thị (Step 2)
     */
    public boolean isRegistrationFormDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
            return driver.findElement(firstNameInput).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Kiểm tra lỗi email đã tồn tại (Step 1)
     */
    public boolean isEmailAlreadyRegisteredErrorDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(createAccountError));
            return driver.findElement(createAccountError).getText().contains("already");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * STEP 2: Chọn title (Mr/Mrs)
     */
    public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) {
            driver.findElement(titleMr).click();
        } else {
            driver.findElement(titleMrs).click();
        }
    }

    /**
     * Điền thông tin cá nhân
     */
    public void fillPersonalInformation(String firstName, String lastName, String password) {
        if (firstName != null) {
            driver.findElement(firstNameInput).clear();
            driver.findElement(firstNameInput).sendKeys(firstName);
        }
        if (lastName != null) {
            driver.findElement(lastNameInput).clear();
            driver.findElement(lastNameInput).sendKeys(lastName);
        }
        if (password != null) {
            driver.findElement(passwordInput).clear();
            driver.findElement(passwordInput).sendKeys(password);
        }
    }

    /**
     * Chọn ngày sinh (dropdown)
     */
    public void selectDateOfBirth(String day, String month, String year) {
        if (day != null && !day.isEmpty()) {
            Select daySelect = new Select(driver.findElement(dayDropdown));
            daySelect.selectByValue(day);
        }
        if (month != null && !month.isEmpty()) {
            Select monthSelect = new Select(driver.findElement(monthDropdown));
            monthSelect.selectByValue(month);
        }
        if (year != null && !year.isEmpty()) {
            Select yearSelect = new Select(driver.findElement(yearDropdown));
            yearSelect.selectByValue(year);
        }
    }

    /**
     * Chọn newsletter
     */
    public void selectNewsletter(boolean subscribe) {
        WebElement checkbox = driver.findElement(newsletterCheckbox);
        if (subscribe && !checkbox.isSelected()) {
            checkbox.click();
        } else if (!subscribe && checkbox.isSelected()) {
            checkbox.click();
        }
    }

    /**
     * Điền thông tin địa chỉ
     */
    public void fillAddressInformation(String firstName, String lastName, String address,
            String city, String zipCode, String mobilePhone) {
        if (firstName != null) {
            driver.findElement(addressFirstName).clear();
            driver.findElement(addressFirstName).sendKeys(firstName);
        }
        if (lastName != null) {
            driver.findElement(addressLastName).clear();
            driver.findElement(addressLastName).sendKeys(lastName);
        }
        if (address != null) {
            driver.findElement(addressInput).clear();
            driver.findElement(addressInput).sendKeys(address);
        }
        if (city != null) {
            driver.findElement(cityInput).clear();
            driver.findElement(cityInput).sendKeys(city);
        }
        if (zipCode != null) {
            driver.findElement(zipCodeInput).clear();
            driver.findElement(zipCodeInput).sendKeys(zipCode);
        }
        if (mobilePhone != null) {
            driver.findElement(mobilePhoneInput).clear();
            driver.findElement(mobilePhoneInput).sendKeys(mobilePhone);
        }
    }

    /**
     * Chọn State từ dropdown (phụ thuộc Country)
     */
    public void selectState(String stateName) {
        wait.until(ExpectedConditions.elementToBeClickable(stateDropdown));
        Select stateSelect = new Select(driver.findElement(stateDropdown));
        stateSelect.selectByVisibleText(stateName);
    }

    /**
     * Chọn Country từ dropdown
     */
    public void selectCountry(String countryName) {
        Select countrySelect = new Select(driver.findElement(countryDropdown));
        countrySelect.selectByVisibleText(countryName);
        // Đợi state dropdown load lại
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Scroll xuống nút Register và click
     */
    public void scrollAndClickRegister() {
        WebElement registerBtn = driver.findElement(registerButton);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerBtn);
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        registerBtn.click();
    }

    /**
     * Kiểm tra đăng ký thành công
     */
    public boolean isRegistrationSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(myAccountHeading));
            String heading = driver.findElement(myAccountHeading).getText();
            return heading.contains("MY ACCOUNT");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Lấy thông báo lỗi chung
     */
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessages));
            return driver.findElement(errorMessages).getText();
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * Kiểm tra có lỗi hiển thị không
     */
    public boolean hasErrors() {
        try {
            return driver.findElements(errorMessages).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Lấy giá trị email đã điền sẵn ở Step 2
     */
    public String getPrefilledEmail() {
        return driver.findElement(emailInput).getAttribute("value");
    }

    /**
     * Điền form đầy đủ để đăng ký thành công
     */
    public void fillCompleteRegistrationForm(String title, String firstName, String lastName,
            String password, String day, String month, String year,
            String address, String city, String state, String zipCode,
            String country, String mobilePhone) {
        selectTitle(title);
        fillPersonalInformation(firstName, lastName, password);
        selectDateOfBirth(day, month, year);
        selectNewsletter(true);

        fillAddressInformation(firstName, lastName, address, city, zipCode, mobilePhone);
        selectCountry(country);
        selectState(state);

        scrollAndClickRegister();
    }
}
