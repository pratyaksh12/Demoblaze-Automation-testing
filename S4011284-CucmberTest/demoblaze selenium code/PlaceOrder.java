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
public class PlaceOrder {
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
    public void testPlaceOrder() throws InterruptedException {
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
       alert.getText();
       alert.accept();

        //Navigate to cart page
        driver.get("https://demoblaze.com/cart.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //add code for testing
        //Click Place Order button
        WebElement placeOrderBtn = driver.findElement(By.xpath("//button[@data-target='#orderModal']"));
        placeOrderBtn.click();
        
        //Wait for modal to appear
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        Thread.sleep(500);
        
        //Fill in the order form
        driver.findElement(By.id("name")).sendKeys("Test User");
        Thread.sleep(300);
        driver.findElement(By.id("country")).sendKeys("Test Country");
        Thread.sleep(300);
        driver.findElement(By.id("city")).sendKeys("Test City");
        Thread.sleep(300);
        driver.findElement(By.id("card")).sendKeys("1234567890123456");
        Thread.sleep(300);
        driver.findElement(By.id("month")).sendKeys("12");
        Thread.sleep(300);
        driver.findElement(By.id("year")).sendKeys("2025");
        Thread.sleep(300);
        
        //Click Purchase button
        WebElement purchaseBtn = driver.findElement(By.xpath("//button[@onclick='purchaseOrder()']"));
        purchaseBtn.click();
        
        //Wait for success popup to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class, 'sweet-alert') and contains(@class, 'showSweetAlert')]")));
        Thread.sleep(500);
        
        //Verify "Thank you for your purchase!" message
        WebElement thankYouMessage = driver.findElement(By.xpath("//h2[text()='Thank you for your purchase!']"));
        assertTrue(thankYouMessage.isDisplayed(), "Thank you message should be displayed");
        assertEquals("Thank you for your purchase!", thankYouMessage.getText(), "Success message should match");
        
        //Click OK button to confirm
        WebElement confirmBtn = driver.findElement(By.xpath("//button[contains(@class, 'confirm') and contains(@class, 'btn-primary')]"));
        confirmBtn.click();
        Thread.sleep(500);
    }

    @Test
    @Order(2)
    public void testPlaceOrderWithoutName() throws InterruptedException {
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
       alert.getText();
       alert.accept();

        //Navigate to cart page
        driver.get("https://demoblaze.com/cart.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //Click Place Order button
        WebElement placeOrderBtn = driver.findElement(By.xpath("//button[@data-target='#orderModal']"));
        placeOrderBtn.click();
        Thread.sleep(500);
        
        //Fill in the order form - skip name field
        driver.findElement(By.id("country")).sendKeys("Test Country");
        Thread.sleep(300);
        driver.findElement(By.id("city")).sendKeys("Test City");
        Thread.sleep(300);
        driver.findElement(By.id("card")).sendKeys("1234567890123456");
        Thread.sleep(300);
        driver.findElement(By.id("month")).sendKeys("12");
        Thread.sleep(300);
        driver.findElement(By.id("year")).sendKeys("2025");
        Thread.sleep(300);
        
        //Click Purchase button
        WebElement purchaseBtn = driver.findElement(By.xpath("//button[@onclick='purchaseOrder()']"));
        purchaseBtn.click();
        
        //Wait for error alert to appear
        wait.until(ExpectedConditions.alertIsPresent());
        Alert errorAlert = driver.switchTo().alert();
        String errorMessage = errorAlert.getText();
        
        //Verify error message
        assertEquals("Please fill out Name and Creditcard.", errorMessage, "Error message should match");
        
        //Close the alert
        errorAlert.accept();
    }

    @Test
    @Order(3)
    public void testPlaceOrderWithoutCard() throws InterruptedException {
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
       alert.getText();
       alert.accept();

        //Navigate to cart page
        driver.get("https://demoblaze.com/cart.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        //Click Place Order button
        WebElement placeOrderBtn = driver.findElement(By.xpath("//button[@data-target='#orderModal']"));
        placeOrderBtn.click();
        Thread.sleep(500);
        
        //Fill in the order form - skip card field
        driver.findElement(By.id("name")).sendKeys("Test User");
        Thread.sleep(300);
        driver.findElement(By.id("country")).sendKeys("Test Country");
        Thread.sleep(300);
        driver.findElement(By.id("city")).sendKeys("Test City");
        Thread.sleep(300);
        driver.findElement(By.id("month")).sendKeys("12");
        Thread.sleep(300);
        driver.findElement(By.id("year")).sendKeys("2025");
        Thread.sleep(300);
        
        //Click Purchase button
        WebElement purchaseBtn = driver.findElement(By.xpath("//button[@onclick='purchaseOrder()']"));
        purchaseBtn.click();
        
        //Wait for error alert to appear
        wait.until(ExpectedConditions.alertIsPresent());
        Alert errorAlert = driver.switchTo().alert();
        String errorMessage = errorAlert.getText();
        
        //Verify error message
        assertEquals("Please fill out Name and Creditcard.", errorMessage, "Error message should match");
        
        //Close the alert
        errorAlert.accept();
    }

    @AfterAll
    // Close the browser after all tests are complete
    public static void closeBrowser() {
        driver.quit();
    }
}
