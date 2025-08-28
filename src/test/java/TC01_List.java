import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.P01_List;

import java.time.Duration;

public class TC01_List {
    private WebDriver driver;
    private P01_List p01List;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // setup first
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/selectable");
    }

    @Test
    public void listTest() {
        p01List = new P01_List(driver);

        // Verify list tab is active by default
        Assert.assertTrue(p01List.isActiveByDefault(), "List tab should be active by default");

        // Select item and verify it becomes active
        boolean isActive = p01List.selectListElement();
        Assert.assertTrue(isActive, "Item 'Dapibus ac facilisis in' should become active after selection");
    }

    @AfterMethod
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }
}
