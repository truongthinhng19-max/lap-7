package dtm.data;

import org.testng.annotations.DataProvider;

public class DangNhapData {

    @DataProvider(name = "du_lieu_dang_nhap")
    public Object[][] getData() {
        // TODO: Sinh viên tự điền dữ liệu vào đây
        // Mỗi dòng: {username, password, ketQuaMongDoi, moTa}
        // ketQuaMongDoi: "THANH_CONG", "THAT_BAI", "BI_KHOA", "UI_LOI", "CHAM",
        // "LOI_CHUC_NANG"

        return new Object[][] {
                // Tất cả tài khoản hợp lệ được cung cấp bởi saucedemo.com
                { "standard_user", "secret_sauce", "THANH_CONG", "Tài khoản hợp lệ - standard user" },
                { "problem_user", "secret_sauce", "UI_LOI", "Tài khoản hợp lệ nhưng có lỗi UI" },
                { "performance_glitch_user", "secret_sauce", "CHAM", "Tài khoản hợp lệ nhưng tải trang chậm" },
                { "error_user", "secret_sauce", "LOI_CHUC_NANG", "Tài khoản hợp lệ nhưng một số action bị lỗi" },
                { "visual_user", "secret_sauce", "UI_LOI", "Tài khoản hợp lệ nhưng có lỗi hiển thị" },

                // Tài khoản bị khóa
                { "locked_out_user", "secret_sauce", "BI_KHOA", "Tài khoản bị khóa" },

                // Tài khoản không tồn tại (username / password từ đặt)
                { "invalid_user", "wrong_password", "THAT_BAI", "Tài khoản không tồn tại" },
                { "user_khong_ton_tai", "mat_khau_sai", "THAT_BAI", "Username và password đều sai" },
                { "standard_user", "wrong_password", "THAT_BAI", "Username đúng nhưng password sai" },
                { "wrong_user", "secret_sauce", "THAT_BAI", "Username sai nhưng password đúng" },

                // Để trống username, để trống password, để trống cả hai
                { "", "secret_sauce", "THAT_BAI", "Username trống, password có giá trị" },
                { "standard_user", "", "THAT_BAI", "Username có giá trị, password trống" },
                { "", "", "THAT_BAI", "Cả username và password đều trống" },

                // Username có ký tự đặc biệt, khoảng trắng đầu/cuối
                { "user@#$%", "secret_sauce", "THAT_BAI", "Username chứa ký tự đặc biệt" },
                { "user name", "secret_sauce", "THAT_BAI", "Username có khoảng trắng ở giữa" },
                { " standard_user", "secret_sauce", "THAT_BAI", "Username có khoảng trắng ở đầu" },
                { "standard_user ", "secret_sauce", "THAT_BAI", "Username có khoảng trắng ở cuối" },
                { " standard_user ", "secret_sauce", "THAT_BAI", "Username có khoảng trắng cả đầu và cuối" },

                // Password với các trường hợp đặc biệt
                { "standard_user", " secret_sauce", "THAT_BAI", "Password có khoảng trắng ở đầu" },
                { "standard_user", "secret_sauce ", "THAT_BAI", "Password có khoảng trắng ở cuối" },

                // Giá trị null (phải xử lý trong test method)
                { null, "secret_sauce", "THAT_BAI", "Username là null" },
                { "standard_user", null, "THAT_BAI", "Password là null" },
                { null, null, "THAT_BAI", "Cả username và password đều null" },
        };
    }
}
