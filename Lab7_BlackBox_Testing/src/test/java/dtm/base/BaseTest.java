package dtm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public abstract class BaseTest {
    // TODO: Khởi tạo ThreadLocal<WebDriver> để hỗ trợ parallel execution
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void setup(ITestResult result) {
        // TODO: Khởi tạo ChromeDriver qua WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Cấu hình ChromeOptions để maximize window, set implicit wait 10s
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        WebDriver webDriver = new ChromeDriver(options);
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.set(webDriver);

        // TODO: Ghi log tên test đang chạy
        System.out.println("Starting test: " + result.getMethod().getMethodName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // TODO: Nếu result là FAILURE → chụp screenshot lưu vào /screenshots/
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("Test FAILED: " + result.getMethod().getMethodName());
            takeScreenshot(result.getMethod().getMethodName());
        }

        WebDriver webDriver = getDriver();
        if (webDriver != null) {
            webDriver.quit();
            driver.remove();
        }
    }

    public WebDriver getDriver() {
        // TODO: Trả về driver của thread hiện tại
        return driver.get();
    }

    /**
     * Chụp screenshot khi test FAIL
     * 
     * @param testName Tên của test case bị fail
     */
    private void takeScreenshot(String testName) {
        try {
            WebDriver webDriver = getDriver();
            if (webDriver != null) {
                TakesScreenshot ts = (TakesScreenshot) webDriver;
                File source = ts.getScreenshotAs(OutputType.FILE);

                // Tạo thư mục screenshots nếu chưa tồn tại
                File screenshotDir = new File("screenshots");
                if (!screenshotDir.exists()) {
                    screenshotDir.mkdirs();
                }

                // Tạo tên file với timestamp
                String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
                String fileName = testName + "_" + timestamp + ".png";
                File destination = new File(screenshotDir, fileName);

                // Copy file screenshot
                FileUtils.copyFile(source, destination);

                System.out.println("Screenshot captured: " + destination.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
