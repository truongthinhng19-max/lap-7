package dtm.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * TestNG Listener để log và theo dõi kết quả test
 * Tự động ghi log cho mỗi test case: bắt đầu, thành công, thất bại, bỏ qua
 */
public class TestListener implements ITestListener {

    private static final String LOG_FILE = "test-execution.log";
    private int totalTests = 0;
    private int passedTests = 0;
    private int failedTests = 0;
    private int skippedTests = 0;

    @Override
    public void onStart(ITestContext context) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  Bắt đầu Test Suite: " + context.getName());
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        logToFile("=== Test Suite Started: " + context.getName() + " ===");
        logToFile("Start Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  Kết thúc Test Suite: " + context.getName());
        System.out.println("║  Tổng số tests: " + totalTests);
        System.out.println("║  ✓ Passed: " + passedTests);
        System.out.println("║  ✗ Failed: " + failedTests);
        System.out.println("║  ⊘ Skipped: " + skippedTests);
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        logToFile("=== Test Suite Finished: " + context.getName() + " ===");
        logToFile("End Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        logToFile("Total Tests: " + totalTests);
        logToFile("Passed: " + passedTests);
        logToFile("Failed: " + failedTests);
        logToFile("Skipped: " + skippedTests);
        logToFile("============================================\n");
    }

    @Override
    public void onTestStart(ITestResult result) {
        totalTests++;
        System.out.println("\n► Bắt đầu Test: " + result.getMethod().getMethodName());
        System.out.println("  Class: " + result.getTestClass().getName());
        System.out.println("  Description: " + result.getMethod().getDescription());

        logToFile(">>> Test Started: " + result.getMethod().getMethodName());
        logToFile("    Class: " + result.getTestClass().getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        passedTests++;
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("✓ PASSED: " + result.getMethod().getMethodName() + " (" + duration + "ms)");

        logToFile("✓ Test PASSED: " + result.getMethod().getMethodName());
        logToFile("  Duration: " + duration + "ms");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        failedTests++;
        long duration = result.getEndMillis() - result.getStartMillis();
        System.out.println("✗ FAILED: " + result.getMethod().getMethodName() + " (" + duration + "ms)");
        System.out.println("  Lỗi: " + result.getThrowable().getMessage());

        logToFile("✗ Test FAILED: " + result.getMethod().getMethodName());
        logToFile("  Duration: " + duration + "ms");
        logToFile("  Error: " + result.getThrowable().getMessage());
        logToFile("  Screenshot được lưu tại: screenshots/" + result.getMethod().getMethodName() + "_*.png");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        skippedTests++;
        System.out.println("⊘ SKIPPED: " + result.getMethod().getMethodName());

        logToFile("⊘ Test SKIPPED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        System.out.println("⚠ Test failed but within success percentage: " + result.getMethod().getMethodName());
    }

    /**
     * Ghi log vào file
     */
    private void logToFile(String message) {
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
                PrintWriter pw = new PrintWriter(fw)) {
            pw.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + " - " + message);
        } catch (IOException e) {
            System.err.println("Không thể ghi log vào file: " + e.getMessage());
        }
    }
}
