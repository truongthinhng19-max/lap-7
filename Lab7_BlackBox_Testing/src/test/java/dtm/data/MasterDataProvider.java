package dtm.data;

import org.testng.annotations.DataProvider;

public class MasterDataProvider {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
                { "standard_user", "secret_sauce", true },
                { "locked_out_user", "secret_sauce", false },
                { "problem_user", "secret_sauce", true },
                { "performance_glitch_user", "secret_sauce", true },
                { "invalid_user", "wrong_password", false }
        };
    }

    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        return new Object[][] {
                { "standard_user", "secret_sauce" },
                { "problem_user", "secret_sauce" }
        };
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
                { "", "", "Username is required" },
                { "standard_user", "", "Password is required" },
                { "", "secret_sauce", "Username is required" },
                { "invalid_user", "wrong_password", "Username and password do not match" }
        };
    }

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return new Object[][] {
                { "John", "Doe", "12345" },
                { "Jane", "Smith", "54321" },
                { "Test", "User", "99999" }
        };
    }

    @DataProvider(name = "invalidCheckoutData")
    public Object[][] invalidCheckoutData() {
        return new Object[][] {
                { "", "Doe", "12345", "Error: First Name is required" },
                { "John", "", "12345", "Error: Last Name is required" },
                { "John", "Doe", "", "Error: Postal Code is required" }
        };
    }
}
