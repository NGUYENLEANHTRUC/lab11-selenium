package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import framework.base.BaseTest;
import framework.config.ConfigReader;
import framework.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedStatus, String description) {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);
        // Bạn có thể thêm các dòng Assert ở đây tùy theo Lab 9 của bạn
    }

    @DataProvider(name = "loginData")
    public Object[][] provideLoginData() {
        // Fix: Ưu tiên lấy từ biến môi trường GitHub, nếu không có thì lấy từ file config
        String user = System.getenv("APP_USERNAME");
        String pass = System.getenv("APP_PASSWORD");

        if (user == null || user.isEmpty()) {
            user = ConfigReader.getInstance().getAppUsername();
        }
        if (pass == null || pass.isEmpty()) {
            pass = ConfigReader.getInstance().getAppPassword();
        }

        return new Object[][]{
            {user, pass, "SUCCESS", "Đăng nhập từ CI/CD"}
        };
    }
}