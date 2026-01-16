package org.example;


import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;

import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpiraTestConfiguration(
        url = "https://rmit.spiraservice.net/",
        login = "s4011284",
        rssToken = "{B75EC348-64E7-498D-BA08-E06C05079888}",
        projectId = 605
)

public class TestPlaceOrder {
    private static ChromeDriver driver;
    private static String randomname;
    private String actualResults;
    private String expectedResults;

    @BeforeAll
    // Setup the driver here through @BeforeAll; this method runs once for all test classes
    public static void setup() {
        randomname = UUID.randomUUID().toString();
        System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/S4011284/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://demoblaze.com/");
        driver.findElement(By.linkText("Sign up")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));

        driver.findElement(By.id("sign-username")).sendKeys(randomname);
        driver.findElement(By.id("sign-password")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();

        alert.accept();

        driver.findElement(By.id("login2")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        driver.findElement(By.id("loginusername")).sendKeys(randomname);
        driver.findElement(By.id("loginpassword")).sendKeys("1234567890");

        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @SpiraTestCase(testCaseId = 41054)
    @Test
    public void testOrderWithCartItems(){
        driver.get("https://demoblaze.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/h2")));

        driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        driver.findElement(By.linkText("Cart")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")));

        driver.findElement(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        driver.findElement(By.id("name")).sendKeys(randomname);
        driver.findElement(By.id("country")).sendKeys("Australia");
        driver.findElement(By.id("city")).sendKeys("Melbourne");
        driver.findElement(By.id("card")).sendKeys("128307510234");
        driver.findElement(By.id("month")).sendKeys("October");
        driver.findElement(By.id("year")).sendKeys("2025");
        driver.findElement(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[10]/h2")));

        expectedResults = "Thank you for your purchase!";
        actualResults = driver.findElement(By.xpath("/html/body/div[10]/h2")).getText();

        assertEquals(expectedResults, actualResults);

        driver.findElement(By.xpath("/html/body/div[10]/div[7]/div/button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
    }

    @SpiraTestCase(testCaseId = 41056)
    @Test
    public void testOrderWithEmptyCart(){
        driver.get("https://demoblaze.com/");
        driver.get("https://demoblaze.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        driver.findElement(By.linkText("Cart")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")));

        driver.findElement(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

        driver.findElement(By.id("name")).sendKeys(randomname);
        driver.findElement(By.id("country")).sendKeys("Australia");
        driver.findElement(By.id("city")).sendKeys("Melbourne");
        driver.findElement(By.id("card")).sendKeys("128307510234");
        driver.findElement(By.id("month")).sendKeys("October");
        driver.findElement(By.id("year")).sendKeys("2025");
        driver.findElement(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div[10]/h2")));

        expectedResults = "Thank you for your purchase!";
        actualResults = driver.findElement(By.xpath("/html/body/div[10]/h2")).getText();

        assertEquals(expectedResults, actualResults);

        driver.findElement(By.xpath("/html/body/div[10]/div[7]/div/button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
    }

    @SpiraTestCase(testCaseId = 41057)
    @Test
    public void testOrderWithEmptyFields(){

        driver.get("https://demoblaze.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));

        driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[1]/div/div/h4/a")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/h2")));

        driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        driver.findElement(By.linkText("Cart")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")));
        driver.findElement(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        driver.findElement(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert1 = driver.switchTo().alert();

        expectedResults = "Please fill out Name and Creditcard.";
        actualResults = alert1.getText();
        assertEquals(expectedResults, actualResults);
        alert1.accept();

    }



}

