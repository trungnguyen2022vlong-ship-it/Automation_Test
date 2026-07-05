package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginSuccess() throws InterruptedException {

        driver.get("https://management.yoedu.vn/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin", "admin@123");

        Thread.sleep(10000);
    }
}