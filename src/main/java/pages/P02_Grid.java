package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class P02_Grid {
    private WebDriver driver;
    private WebDriverWait wait;
    private final  By grid= By.xpath("//a[text()=\"Grid\"]");
    private final  By selectedGridItem= By.xpath("//li[text()=\"Three\"]");
    public P02_Grid(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //click grid
    public boolean clickOnGrid(){
     WebElement element=wait.until(ExpectedConditions.elementToBeClickable(grid));
        // Scroll into view first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        // Force click via JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        return element.getAttribute("class").contains("active");

    }
    //select item
    public boolean selectGridItem(){
        WebElement gridelement=wait.until(ExpectedConditions.elementToBeClickable(selectedGridItem));
        // Scroll into view first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", gridelement);
        // Force click via JavaScript
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", gridelement);
        return gridelement.getAttribute("class").contains("active");

    }

}
