package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.DangNhapData;
import dtm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_DangNhapTest extends BaseTest {
    private static final String BASE_URL = "https://www.saucedemo.com/";

    @Test(dataProvider = "du_lieu_dang_nhap", dataProviderClass = DangNhapData.class, groups = { "smoke",
            "regression" }, description = "Kiểm thử đăng nhập với nhiều bộ dữ liệu")
    public void kiemThuDangNhap(String username, String password,
            String ketQuaMongDoi, String moTa) {
        // TODO1: Khởi tạo loginPage
        LoginPage loginPage = new LoginPage(getDriver());

        // TODO2: Thực hiện đăng nhập
        System.out.println("========================================");
        System.out.println("Đang chạy test: " + moTa);
        System.out.println("Username: " + (username != null ? username : "null"));
        System.out.println("Password: " + (password != null ? password : "null"));
        System.out.println("Kết quả mong đợi: " + ketQuaMongDoi);

        loginPage.navigate(BASE_URL);
        loginPage.dangNhap(username, password);

        // TODO3: Nhận kết quả đã đạt qua dữ liệu vào ketQuaMongDoi
        // TODO4: Assert kết quả với message chứa moTa

        // Đợi 1 giây để trang load
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // TODO5: Dùng switch/if để xử lý các loại kết quả khi so sánh giữa kết quả mong
        // đợi với kết quả thực tế
        switch (ketQuaMongDoi) {
            case "THANH_CONG":
                Assert.assertTrue(loginPage.isDangOiTrangSanPham(),
                        "Test FAILED - " + moTa + ": Đăng nhập thành công nhưng không chuyển sang trang inventory.");
                System.out.println("✓ Kết quả: PASS - Đăng nhập thành công");
                break;

            case "THAT_BAI":
                String errorMsg = loginPage.layThongBaoLoi();
                Assert.assertFalse(loginPage.isDangOiTrangSanPham(),
                        "Test FAILED - " + moTa + ": Đăng nhập thất bại nhưng vẫn chuyển sang trang inventory.");
                Assert.assertNotNull(errorMsg,
                        "Test FAILED - " + moTa + ": Không có thông báo lỗi hiển thị.");
                System.out.println("✓ Kết quả: PASS - Đăng nhập thất bại như mong đợi. Lỗi: " + errorMsg);
                break;

            case "BI_KHOA":
                String lockedMsg = loginPage.layThongBaoLoi();
                Assert.assertTrue(lockedMsg != null && lockedMsg.contains("locked out"),
                        "Test FAILED - " + moTa + ": Thông báo lỗi không chứa 'locked out'.");
                System.out.println("✓ Kết quả: PASS - Tài khoản bị khóa. Lỗi: " + lockedMsg);
                break;

            case "UI_LOI":
                // Đăng nhập thành công nhưng UI có vấn đề
                Assert.assertTrue(loginPage.isDangOiTrangSanPham(),
                        "Test FAILED - " + moTa + ": Không chuyển đến trang sản phẩm.");
                System.out.println("✓ Kết quả: PASS - Đăng nhập được nhưng UI có lỗi (problem_user/visual_user)");
                break;

            case "CHAM":
                // Đăng nhập thành công nhưng chậm
                Assert.assertTrue(loginPage.isDangOiTrangSanPham(),
                        "Test FAILED - " + moTa + ": Không chuyển đến trang sản phẩm.");
                System.out.println("✓ Kết quả: PASS - Đăng nhập thành công nhưng tải chậm (performance_glitch_user)");
                break;

            case "LOI_CHUC_NANG":
                // Đăng nhập thành công nhưng một số chức năng lỗi
                Assert.assertTrue(loginPage.isDangOiTrangSanPham(),
                        "Test FAILED - " + moTa + ": Không chuyển đến trang sản phẩm.");
                System.out.println("✓ Kết quả: PASS - Đăng nhập thành công nhưng có lỗi chức năng (error_user)");
                break;

            default:
                Assert.fail("Kết quả mong đợi không hợp lệ: " + ketQuaMongDoi);
        }

        System.out.println("========================================\n");
    }
}
