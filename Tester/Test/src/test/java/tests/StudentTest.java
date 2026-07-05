package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.StudentPage;

public class StudentTest extends BaseTest {

    @Test
    public void searchStudent() throws InterruptedException {

        driver.get("https://management.yoedu.vn/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin", "admin@123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.openStudentPage();

        StudentPage studentPage = new StudentPage(driver);

        Assert.assertEquals(studentPage.getPageTitle(), "Học viên");

        studentPage.searchStudent("Nguyễn Hiếu Trung");
        Thread.sleep(10000);
    }

    @Test
    public void openAddStudentPopup() throws InterruptedException {

        driver.get("https://management.yoedu.vn/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("admin", "admin@123");

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.openStudentPage();

        StudentPage studentPage = new StudentPage(driver);

        System.out.println("Đã mở trang học viên");

        studentPage.clickAddStudent();

        Thread.sleep(1000);

        studentPage.enterParentPhone("0912345678");
        studentPage.enterParentName("Nguyễn Văn A");
        studentPage.enterEmail("abc@gmail.com");
        studentPage.enterPassword("123456");
        studentPage.enterAddress("TP.HCM");
        Thread.sleep(10000);
        studentPage.selectParentGender("Nam");
        Thread.sleep(10000);
        studentPage.enterStudentName("Nguyễn Hiếu Trung");
        studentPage.enterStudentCode("HV001");
        studentPage.enterStudentPhone("0987654321");
        studentPage.enterSchool("Đại học ABC");
        studentPage.enterDescription("Học thử");
        studentPage.enterNote("Test Selenium");

        Thread.sleep(10000);
    }
}