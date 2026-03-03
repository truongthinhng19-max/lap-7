package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private WebDriver driver;

    // Locators
    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By postalCodeInput = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By cancelButton = By.id("cancel");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By completeHeader = By.className("complete-header");
    private By summaryTotal = By.className("summary_total_label");
    private By summarySubtotal = By.className("summary_subtotal_label");
    private By summaryTax = By.className("summary_tax_label");
    private By backHomeButton = By.id("back-to-products");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String firstName) {
        driver.findElement(firstNameInput).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        driver.findElement(postalCodeInput).sendKeys(postalCode);
    }

    public void fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getCompleteHeader() {
        try {
            return driver.findElement(completeHeader).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isCheckoutComplete() {
        return driver.getCurrentUrl().contains("checkout-complete");
    }

    /**
     * Lấy Item total (chưa thuế)
     */
    public double getItemTotal() {
        try {
            String subtotalText = driver.findElement(summarySubtotal).getText();
            // Format: "Item total: $29.99"
            String priceText = subtotalText.split("\\$")[1];
            return Double.parseDouble(priceText);
        } catch (Exception e) {
            return 0.0;
        }
    }

    /**
     * Lấy Tax (8% của Item total)
     */
    public double getTax() {
        try {
            String taxText = driver.findElement(summaryTax).getText();
            // Format: "Tax: $2.40"
            String priceText = taxText.split("\\$")[1];
            return Double.parseDouble(priceText);
        } catch (Exception e) {
            return 0.0;
        }
    }

    /**
     * Lấy Total (Item total + Tax)
     */
    public double getTotal() {
        try {
            String totalText = driver.findElement(summaryTotal).getText();
            // Format: "Total: $32.39"
            String priceText = totalText.split("\\$")[1];
            return Double.parseDouble(priceText);
        } catch (Exception e) {
            return 0.0;
        }
    }

    /**
     * Nhấn nút Back Home sau khi hoàn thành checkout
     */
    public void clickBackHome() {
        try {
            driver.findElement(backHomeButton).click();
        } catch (Exception e) {
            System.out.println("Back Home button not found");
        }
    }
}
