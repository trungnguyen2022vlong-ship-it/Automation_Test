package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class StudentPage {

    WebDriver driver;
    WebDriverWait wait;

    public StudentPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Tiêu đề
    By lblTitle = By.id("tableTitle");

    // Ô tìm kiếm
    By txtSearch = By.xpath("//input[@placeholder='Tìm kiếm ...']");

    //nút thêm
    By btnAdd = By.cssSelector("button[aria-label='add']");

    By txtPassword = By.xpath("//input[@type='password']");
    By txtStudentCode =
            By.xpath("//label[contains(.,'Mã học viên')]/following::input[1]");
    // ===== Thông tin phụ huynh =====
    By txtParentPhone = By.xpath("//label[.//span[contains(text(),'Số điện thoại phụ huynh')]]/following-sibling::div//input");
    By txtParentName = By.xpath(
            "//span[contains(text(),'Tên phụ huynh')]/ancestor::label/following-sibling::div//input"
    );
    By txtEmail = By.xpath("//label[.//span[contains(text(),'Email')]]/following-sibling::div//input");
    By txtAddress = By.xpath("//label[.//span[contains(text(),'Địa chỉ')]]/following-sibling::div//input");
    // ===== Thông tin học viên =====
    By txtStudentName = By.xpath("//label[contains(.,'Tên học viên')]/following::input[1]");    By txtStudentPhone = By.xpath("//label[.//span[contains(text(),'Số điện thoại học viên')]]/following-sibling::div//input");
    By txtDescription = By.xpath("//label[.//span[contains(text(),'Diễn giải')]]/following-sibling::div//input");
    By txtSchool = By.xpath("//label[.//span[contains(text(),'Trường đang học')]]/following-sibling::div//input");
    By txtNote = By.xpath("//label[.//span[contains(text(),'Ghi chú')]]/following-sibling::div//input");
    By txtBirthday = By.xpath("//input[@placeholder='DD/MM/YYYY']");
    public String getPageTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(lblTitle)
        ).getText();
    }

    public void searchStudent(String keyword) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(txtSearch));

        driver.findElement(txtSearch).clear();
        driver.findElement(txtSearch).sendKeys(keyword);
        driver.findElement(txtSearch).sendKeys(Keys.ENTER);
    }
    public void clickAddStudent() {

        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(btnAdd));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", addButton);
    }
    public void enterParentPhone(String phone) throws InterruptedException {
        type(txtParentPhone, phone);
    }

    public void enterParentName(String name) throws InterruptedException {
        type(txtParentName, name);
    }

    public void enterEmail(String email) throws InterruptedException {
        type(txtEmail, email);
    }

    public void enterPassword(String password) throws InterruptedException {
        type(txtPassword, password);
    }

    public void enterAddress(String address) throws InterruptedException {
        type(txtAddress, address);
    }

    public void enterStudentName(String name) throws InterruptedException {
        type(txtStudentName, name);
    }

    public void enterStudentCode(String code) throws InterruptedException {
        type(txtStudentCode, code);
    }

    public void enterStudentPhone(String phone) throws InterruptedException {
        type(txtStudentPhone, phone);
    }

    public void enterSchool(String school) throws InterruptedException {
        type(txtSchool, school);
    }

    public void enterDescription(String description) throws InterruptedException {
        type(txtDescription, description);
    }

    public void enterNote(String note) throws InterruptedException {
        type(txtNote, note);
    }
    private void type(By locator, String text) throws InterruptedException {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element);

        Thread.sleep(300);

        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();

        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);

        element.sendKeys(text);
    }
    public void selectParentGender(String gender) throws InterruptedException {

        By cboGender = By.xpath("//label[contains(.,'Giới tính')]/following-sibling::div");

        wait.until(ExpectedConditions.elementToBeClickable(cboGender)).click();

        Thread.sleep(500);

        driver.findElement(By.xpath("//li[normalize-space()='" + gender + "']")).click();

        Thread.sleep(500);

        new Actions(driver)
                .sendKeys(Keys.ESCAPE)
                .perform();
    }
}