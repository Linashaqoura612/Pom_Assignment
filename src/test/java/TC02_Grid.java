import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.P01_List;
import pages.P02_Grid;

import java.time.Duration;

public class TC02_Grid {
    private WebDriver driver;
    private P02_Grid p02Grid;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup(); // setup first
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/selectable");
    }
    @Test
   public void gridTest(){
        p02Grid=new P02_Grid(driver);
        Assert.assertTrue(p02Grid.clickOnGrid());
        Assert.assertTrue(p02Grid.selectGridItem());
    }
    @AfterMethod
    public void quit() {
        if (driver != null) {
            driver.quit();
        }
    }
}
