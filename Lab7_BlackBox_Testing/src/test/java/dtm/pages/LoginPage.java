package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // Locators
    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigate(String url) {
        driver.get(url);
    }

    public void enterUsername(String username) {
        if (username != null) {
            driver.findElement(usernameInput).clear();
            driver.findElement(usernameInput).sendKeys(username);
        }
    }

    public void enterPassword(String password) {
        if (password != null) {
            driver.findElement(passwordInput).clear();
            driver.findElement(passwordInput).sendKeys(password);
        }
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public void dangNhap(String user, String pass) {
        // TODO: Thực hiện đăng nhập đầy đủ
        if (user != null) {
            enterUsername(user);
        }
        if (pass != null) {
            enterPassword(pass);
        }
        clickLoginButton();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String layThongBaoLoi() {
        // TODO: return null;
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public boolean isLoginSuccessful() {
        return driver.getCurrentUrl().contains("inventory");
    }

    public boolean isDangOiTrangSanPham() {
        // TODO: return false;
        return driver.getCurrentUrl().contains("inventory");
    }
}
