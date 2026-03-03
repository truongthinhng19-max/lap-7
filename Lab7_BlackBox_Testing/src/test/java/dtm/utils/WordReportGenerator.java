package dtm.utils;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility để tạo báo cáo Word từ TestNG results
 * Đọc file testng-results.xml và tạo báo cáo dạng bảng
 */
public class WordReportGenerator {

    private static final String REPORT_FILE = "BaoCao_KetQua_Test.txt";
    private static final String TESTNG_RESULTS_XML = "target/surefire-reports/testng-results.xml";

    public static void main(String[] args) {
        generateReport();
    }

    /**
     * Tạo báo cáo từ file testng-results.xml
     */
    public static void generateReport() {
        try {
            File xmlFile = new File(TESTNG_RESULTS_XML);
            if (!xmlFile.exists()) {
                System.err.println("Không tìm thấy file: " + TESTNG_RESULTS_XML);
                System.err.println("Vui lòng chạy tests trước: mvn clean test");
                return;
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            try (FileWriter fw = new FileWriter(REPORT_FILE);
                    PrintWriter pw = new PrintWriter(fw)) {

                // Header
                pw.println("════════════════════════════════════════════════════════════════════════════");
                pw.println("                    BÁO CÁO KẾT QUẢ KIỂM THỬ TỰ ĐỘNG");
                pw.println("                          LAB 7 - BLACK BOX TESTING");
                pw.println("════════════════════════════════════════════════════════════════════════════");
                pw.println();
                pw.println("Ngày tạo báo cáo: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()));
                pw.println();

                // Tổng quan
                Element testngResults = doc.getDocumentElement();
                String passed = testngResults.getAttribute("passed");
                String failed = testngResults.getAttribute("failed");
                String skipped = testngResults.getAttribute("skipped");
                String total = testngResults.getAttribute("total");

                pw.println("1. TỔNG QUAN KẾT QUẢ");
                pw.println("────────────────────────────────────────────────────────────────────────────");
                pw.println(String.format("%-30s: %s", "Tổng số test cases", total));
                pw.println(String.format("%-30s: %s (%.1f%%)", "Số test PASS", passed,
                        Double.parseDouble(passed) / Double.parseDouble(total) * 100));
                pw.println(String.format("%-30s: %s (%.1f%%)", "Số test FAIL", failed,
                        Double.parseDouble(failed) / Double.parseDouble(total) * 100));
                pw.println(String.format("%-30s: %s", "Số test SKIP", skipped));
                pw.println();

                // Chi tiết từng test
                pw.println("2. CHI TIẾT TỪNG TEST CASE");
                pw.println("════════════════════════════════════════════════════════════════════════════");
                pw.println();

                NodeList testCases = doc.getElementsByTagName("test-method");
                int testNo = 1;

                for (int i = 0; i < testCases.getLength(); i++) {
                    Node testCase = testCases.item(i);
                    if (testCase.getNodeType() == Node.ELEMENT_NODE) {
                        Element testElement = (Element) testCase;
                        String isConfig = testElement.getAttribute("is-config");

                        // Bỏ qua config methods
                        if ("true".equals(isConfig)) {
                            continue;
                        }

                        String name = testElement.getAttribute("name");
                        String status = testElement.getAttribute("status");
                        String duration = testElement.getAttribute("duration-ms");
                        String signature = testElement.getAttribute("signature");

                        pw.println("─────────────────────────────────────────────────────────────────────────");
                        pw.println(String.format("Test Case #%d: %s", testNo++, name));
                        pw.println("─────────────────────────────────────────────────────────────────────────");

                        // Trích xuất class name từ signature
                        String className = signature.substring(0, signature.lastIndexOf("."));
                        pw.println(String.format("%-20s: %s", "Test Class", className));
                        pw.println(String.format("%-20s: %s", "Test Method", name));
                        pw.println(String.format("%-20s: %s", "Kết quả", status.equals("PASS") ? "✓ PASS" : "✗ FAIL"));
                        pw.println(String.format("%-20s: %s ms", "Thời gian thực thi", duration));

                        // Nếu test fail, hiển thị thông tin lỗi
                        if ("FAIL".equals(status)) {
                            NodeList exceptions = testElement.getElementsByTagName("exception");
                            if (exceptions.getLength() > 0) {
                                Element exception = (Element) exceptions.item(0);
                                String message = exception.getAttribute("class");
                                pw.println(String.format("%-20s: %s", "Lỗi", message));

                                NodeList messages = exception.getElementsByTagName("message");
                                if (messages.getLength() > 0) {
                                    String errorMsg = messages.item(0).getTextContent();
                                    pw.println(String.format("%-20s: %s", "Chi tiết lỗi", errorMsg));
                                }

                                pw.println(String.format("%-20s: screenshots/%s_*.png", "Screenshot", name));
                            }
                        }
                        pw.println();
                    }
                }

                pw.println("════════════════════════════════════════════════════════════════════════════");
                pw.println("                              KẾT THÚC BÁO CÁO");
                pw.println("════════════════════════════════════════════════════════════════════════════");
            }

            System.out.println("✓ Đã tạo báo cáo thành công: " + REPORT_FILE);
            System.out.println("  Bạn có thể mở file này và copy vào Word để format đẹp hơn.");

        } catch (Exception e) {
            System.err.println("Lỗi khi tạo báo cáo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
