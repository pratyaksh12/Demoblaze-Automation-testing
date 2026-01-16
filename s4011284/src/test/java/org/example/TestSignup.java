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
import java.util.UUID;
import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpiraTestConfiguration(
        url = "https://rmit.spiraservice.net/",
        login = "s4011284",
        rssToken = "{B75EC348-64E7-498D-BA08-E06C05079888}",
        projectId = 605
)

public class TestSignup {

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
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @SpiraTestCase(testCaseId = 41059)
    @Test
    public void testSignupWithNewUser(){

        driver.get("https://demoblaze.com/");
        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        
        driver.findElement(By.id("sign-username")).sendKeys(randomUsername);
        driver.findElement(By.id("sign-password")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "Sign up successful.";
        actualResults = alert.getText();

        assertEquals(expectedResults, actualResults);
        alert.accept();
    }

    @SpiraTestCase(testCaseId = 41060)
    @Test
    public void testSignupWithEmptyUsernameAndPassword(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));

        driver.findElement(By.id("sign-username")).sendKeys("");
        driver.findElement(By.id("sign-password")).sendKeys("");
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "Please fill out Username and Password.";
        actualResults = alert.getText();

        assertEquals(expectedResults, actualResults);
        alert.accept();
    }

    @SpiraTestCase(testCaseId = 41061)
    @Test
    public void testSignupWithAlreadyRegisteredUser(){
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        
        driver.findElement(By.id("sign-username")).sendKeys("pratyaksh");
        driver.findElement(By.id("sign-password")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        expectedResults = "This user already exist.";
        actualResults = alert.getText();
        
        assertEquals(expectedResults, actualResults);
        alert.accept();
    }



}
