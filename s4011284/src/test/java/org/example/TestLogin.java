package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;
import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpiraTestConfiguration(
        url = "https://rmit.spiraservice.net/",
        login = "s4011284",
        rssToken = "{B75EC348-64E7-498D-BA08-E06C05079888}",
        projectId = 605
)

public class TestLogin {
    private static WebDriver driver;
    private String expectedResults;
    private String actualResults;
    private WebElement element;
    private WebDriverWait wait;
    private static String randomUsername;

    @BeforeAll
    public static void setUp() {
        randomUsername = UUID.randomUUID().toString();
        System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/S4011284/chromedriver");
        driver = new ChromeDriver();

        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));

        driver.findElement(By.id("sign-username")).sendKeys(randomUsername);
        driver.findElement(By.id("sign-password")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @SpiraTestCase(testCaseId = 41043)
    @Test
    public void testLoginWithWrongCredentials(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        driver.findElement(By.id("loginusername")).sendKeys("thisisarandomname1234560283");
        driver.findElement(By.id("loginpassword")).sendKeys("123456789034");
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "User does not exist.";
        actualResults = alert.getText();
        
        assertEquals(expectedResults, actualResults);
        alert.accept();
    }

    @SpiraTestCase(testCaseId = 41047)
    @Test
    public void testLoginWithExistingUserButWrongPassword(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        driver.findElement(By.id("loginusername")).sendKeys(randomUsername);
        driver.findElement(By.id("loginpassword")).sendKeys("wrongpassword");
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "Wrong password.";
        actualResults = alert.getText();
        
        assertEquals(expectedResults, actualResults);
        alert.accept();
    }

    @SpiraTestCase(testCaseId = 41048)
    @Test
    public void testLoginWithEmptyFields(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Log in")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        // Don't fill in any fields, just click login
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "Please fill out Username and Password.";
        actualResults = alert.getText();
        
        assertEquals(expectedResults, actualResults);
        alert.accept();
    }


    @SpiraTestCase(testCaseId = 41050)
    @Test
    public void testLoginWithCorrectUsernameAndPassword(){

        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.linkText("Log in")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        driver.findElement(By.id("loginusername")).sendKeys(randomUsername);
        driver.findElement(By.id("loginpassword")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        WebElement welcomeMessage = driver.findElement(By.id("nameofuser"));
        expectedResults = "Welcome "+ randomUsername;
        actualResults = welcomeMessage.getText();

        assertEquals(expectedResults, actualResults);

        driver.findElement(By.id("logout2")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Log in")));
    }
}

