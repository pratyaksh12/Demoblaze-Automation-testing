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
public class AddAndEditCart {
    private static ChromeDriver driver;
    private static String randomizedUsername;

    @BeforeAll
    // Setup the driver here through @BeforeAll; this method runs once for all test classes
    public static void setup() throws InterruptedException {
        System.setProperty("Webdriver.chrome.driver", "chromedriver");
        driver = new ChromeDriver();
        driver.get("https://demoblaze.com/prod.html?idp_=1#");
        randomizedUsername = "user_" + UUID.randomUUID().toString().substring(0, 8); // Generate a random username
        
        //Register a new user
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("sign-username")).sendKeys(randomizedUsername);
        Thread.sleep(1000);
        driver.findElement(By.id("sign-password")).sendKeys("password");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);


        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();

        //login
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("loginusername")).sendKeys(randomizedUsername);
        Thread.sleep(1000);
        driver.findElement(By.id("loginpassword")).sendKeys("password");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);

    }
    
    @Test
    @Order(1)
    public void testAddToCart(){
        //Navigate to item page
        driver.get("https://demoblaze.com/prod.html?idp_=1#");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        //Click add to cart button
        WebElement addToCartBtn = driver.findElement(By.linkText("Add to cart"));
        addToCartBtn.click();
        
        //Wait for alert and verify message
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        
        assertEquals("Product added.", alertText);
        alert.accept();
    }
    
    @Test
    @Order(2)
    public void testEditCart() throws InterruptedException {
        //Navigate to item page
        driver.get("https://demoblaze.com/prod.html?idp_=1#");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        //Add item to cart
        WebElement addToCartBtn = driver.findElement(By.linkText("Add to cart"));
        addToCartBtn.click();
        
        //Wait for alert and accept it
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        //Navigate to cart page
        driver.get("https://demoblaze.com/cart.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        //Wait for cart page to load and get initial total
        Thread.sleep(2000); // Give time for cart to fully load
        
        //get initial total
        WebElement totalElement = driver.findElement(By.id("totalp"));
        String initialTotalText = totalElement.getText().trim();
        int initialTotal = Integer.parseInt(initialTotalText);
        
        //Click delete button
        WebElement deleteBtn = driver.findElement(By.xpath("//a[contains(@onclick, 'deleteItem')]"));
        deleteBtn.click();
        
        //Wait for cart to update and get new total
        Thread.sleep(2000); // Give time for item to be removed
        
        WebElement updatedTotalElement = driver.findElement(By.id("totalp"));
        String newTotalText = updatedTotalElement.getText().trim();
        int newTotal = newTotalText.isEmpty() ? 0 : Integer.parseInt(newTotalText);
        
        //Verify new total is lower than initial total
        assertTrue(newTotal < initialTotal, "New cart total should be lower than initial total");
    }

    @AfterAll
    // Close the browser after all tests are complete
    public static void closeBrowser() {
        driver.quit();
    }
    
}
