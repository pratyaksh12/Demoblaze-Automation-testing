import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

// @SpiraTestConfiguration(
//         url = "https://rmit.spiraservice.net/",
//         login = "s3950689",
//         rssToken = "{0CE00FFD-D4F8-4A03-9745-7EBEEF563E66}",
//         projectId = 260
// )


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BrowseCategories {
    private static ChromeDriver driver;
    private static String randomizedUsername;

    @BeforeAll
    // Setup the driver here through @BeforeAll; this method runs once for all test classes
    public static void setup() {
        System.setProperty("Webdriver.chrome.driver", "chromedriver");
        driver = new ChromeDriver();
        driver.get("https://demoblaze.com/index.html");
    }
    
    @Test
    @Order(1)
    public void testBrowsePhonesCategory(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //click category for phone
        WebElement phoneCategory = driver.findElement(By.xpath("//a[@onclick=\"byCat('phone')\"]"));
        phoneCategory.click();
        
        //wait for the category to load and check if Samsung galaxy s6 is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement samsungGalaxyS6 = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Samsung galaxy s6")
        ));
        
        //verify the element is displayed
        assertTrue(samsungGalaxyS6.isDisplayed(), "Samsung galaxy s6 should be visible after clicking Phones category");
    }
    
    @Test
    @Order(2)
    public void testBrowseLaptopsCategory(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //click category for laptop
        WebElement laptopCategory = driver.findElement(By.xpath("//a[@onclick=\"byCat('notebook')\"]"));
        laptopCategory.click();
        
        //wait for the category to load and check if Sony vaio i5 is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement sonyVaioI5 = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Sony vaio i5")
        ));
        
        //verify the element is displayed
        assertTrue(sonyVaioI5.isDisplayed(), "Sony vaio i5 should be visible after clicking Laptops category");
    }
    
    @Test
    @Order(3)
    public void testBrowseMonitorsCategory(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //click category for monitor
        WebElement monitorCategory = driver.findElement(By.xpath("//a[@onclick=\"byCat('monitor')\"]"));
        monitorCategory.click();
        
        //wait for the category to load and check if Apple monitor 24 is visible
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement appleMonitor24 = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.linkText("Apple monitor 24")
        ));
        
        //verify the element is displayed
        assertTrue(appleMonitor24.isDisplayed(), "Apple monitor 24 should be visible after clicking Monitors category");
    }
    
    @AfterAll
    // Close the browser after all tests are complete
    public static void closeBrowser() {
        driver.quit();
    }
    
}
