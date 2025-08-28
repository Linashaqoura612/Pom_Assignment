package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P01_List {

    private WebDriver driver;
    private WebDriverWait wait;
    private final By listTab = By.id("demo-tab-list");
    private final By elementInList = By.xpath("//li[text()='Dapibus ac facilisis in']");

    // Constructor
    public P01_List(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verify list tab is active by default
    public boolean isActiveByDefault() {
        return driver.findElement(listTab).getAttribute("class").contains("active");
    }

    // Select item and ensure it is active
    public boolean selectListElement() {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(elementInList));
        // Scroll into view first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        // Force click via JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        return element.getAttribute("class").contains("active");
    }
}
