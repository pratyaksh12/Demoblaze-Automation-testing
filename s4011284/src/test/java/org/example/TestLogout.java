package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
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
public class TestLogout {

    private static WebDriver driver;
    private WebElement element;
    private WebDriverWait wait;


    @BeforeAll
    public static void setUp() {
        System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/S4011284/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.findElement(By.linkText("Log in")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));

        driver.findElement(By.id("loginusername")).sendKeys("pratyaksh");
        driver.findElement(By.id("loginpassword")).sendKeys("1234567890");
        driver.findElement(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")).click();
    }

    @AfterAll
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @SpiraTestCase(testCaseId = 41053)
    @Test
    public void testLogout(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        driver.findElement(By.id("logout2")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login2")));

        String expectedResults = "Log in";
        String actualResults = driver.findElement(By.id("login2")).getText();

        assertEquals(expectedResults, actualResults, "Login option should be present after the logout");
    }
}
