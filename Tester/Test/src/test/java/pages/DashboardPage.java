package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class DashboardPage {

    WebDriver driver;
    WebDriverWait wait;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By menuStudent = By.xpath("//p[normalize-space()='Quản lý học viên']");
    By subStudent = By.xpath("//div[normalize-space()='Học viên']");

    By sidebar = By.className("sidebar-menu");

    By txtParentPhone = By.xpath("//input[@type='number']");

    public void openStudentPage() {

        Actions actions = new Actions(driver);

        // Hover vào toàn bộ sidebar để menu bung ra
        WebElement side = wait.until(
                ExpectedConditions.visibilityOfElementLocated(sidebar));

        actions.moveToElement(side).perform();

        // Đợi menu Quản lý học viên hiện đầy đủ
        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(menuStudent));

        menu.click();

        // Đợi menu con Học viên
        WebElement student = wait.until(
                ExpectedConditions.elementToBeClickable(subStudent));

        student.click();
    }
}