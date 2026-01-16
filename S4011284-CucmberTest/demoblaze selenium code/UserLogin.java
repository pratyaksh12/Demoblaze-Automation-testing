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
public class UserLogin {
    private static ChromeDriver driver;
    private static String randomizedUsername;

    @BeforeAll
    // Setup the driver here through @BeforeAll; this method runs once for all test classes
    public static void setup() throws InterruptedException {
        System.setProperty("Webdriver.chrome.driver", "chromedriver");
        driver = new ChromeDriver();
        // assign randomizedUsername to be user_ followed by a random string
        randomizedUsername = "user_" + UUID.randomUUID().toString().substring(0, 8); // Generate a random username
        driver.get("https://demoblaze.com/index.html");
        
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
    }

    @Test
    @Order(1)
    // @SpiraTestCase(testCaseId = 23504)
    public void testLoginWithCorrectCredentials() throws InterruptedException {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("loginusername")).sendKeys(randomizedUsername);
        Thread.sleep(1000);
        driver.findElement(By.id("loginpassword")).sendKeys("password");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);

        //check if the user is logged in
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        WebElement userElement = driver.findElement(By.id("nameofuser"));
        String displayedText = userElement.getText();
        
        assertTrue(displayedText.contains(randomizedUsername), "Expected username '" + randomizedUsername + "' to be displayed, but got: " + displayedText);

        //logout of existing user for next test
        driver.findElement(By.id("logout2")).click();
    }

    @Test
    @Order(2)
    public void testLoginWithWrongPassword() throws InterruptedException {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("loginusername")).sendKeys(randomizedUsername);
        Thread.sleep(1000);
        driver.findElement(By.id("loginpassword")).sendKeys("incorrectpassword");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        assertEquals("Wrong password.", alertText);
        alert.accept();
    }

    @Test
    @Order(3)
    public void testLoginWithEmptyUsername() throws InterruptedException {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("loginusername")).sendKeys("");
        Thread.sleep(1000);
        driver.findElement(By.id("loginpassword")).sendKeys("password");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        assertEquals("Please fill out Username and Password.", alertText);
        alert.accept();
    }

    @Test
    @Order(4)
    public void testLoginWithEmptyPassword() throws InterruptedException {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Thread.sleep(1000);
        driver.findElement(By.id("loginusername")).sendKeys(randomizedUsername);
        Thread.sleep(1000);
        driver.findElement(By.id("loginpassword")).sendKeys("");
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        Thread.sleep(1000);

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        assertEquals("Please fill out Username and Password.", alertText);
        alert.accept();
    }

    @AfterAll
    // Close the browser after all tests are complete
    public static void closeBrowser() {
        driver.quit();
    }
}


