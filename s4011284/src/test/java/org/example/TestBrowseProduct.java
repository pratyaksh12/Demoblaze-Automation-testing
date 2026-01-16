package org.example;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpiraTestConfiguration(
        url = "https://rmit.spiraservice.net/",
        login = "s4011284",
        rssToken = "{B75EC348-64E7-498D-BA08-E06C05079888}",
        projectId = 605
)

public class TestBrowseProduct {
    private static WebDriver driver;

    @BeforeAll
    public static void setUp() {
            System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/S4011284/chromedriver");
            driver = new ChromeDriver();
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @SpiraTestCase(testCaseId = 41037)
    @Test
    public void testBrowseProductCategory(){
        driver.get("https://demoblaze.com/");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.linkText("Phones")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/div[6]/div/div/h4/a")));

        String expectedResult1 = "Sony xperia z5";
        String actualResult1 = driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[6]/div/div/h4/a")).getText();

        driver.findElement(By.linkText("Laptops")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("MacBook Pro")));

        String expectedResult2 = "MacBook Pro";
        String actualResult2 = driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[6]/div/div/h4/a")).getText();

        driver.findElement(By.linkText("Monitors")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("ASUS Full HD")));

        String expectedResult3 = "ASUS Full HD";
        String actualResult3 = driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/div/h4/a")).getText();

        assertAll(
                () -> assertEquals(expectedResult1, actualResult1),
                () -> assertEquals(expectedResult2, actualResult2),
                () -> assertEquals(expectedResult3, actualResult3)
        );

    }

    @SpiraTestCase(testCaseId = 41040)
    @Test
    public void testBrowseProductDetails(){
        driver.get("https://demoblaze.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.linkText("Phones")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/div[6]/div/div/h4/a")));

        driver.findElement(By.linkText("Sony xperia z5")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/div[2]/div/a")));

        String expectedResults = "Sony Xperia Z5 Dual smartphone was launched in September 2015. The phone comes with a 5.20-inch touchscreen display with a resolution of 1080 pixels by 1920 pixels at a PPI of 424 pixels per inch.";
        String actualResults = driver.findElement(By.xpath("//*[@id=\"more-information\"]/p")).getText();

        assertEquals(expectedResults, actualResults);
    }

}
