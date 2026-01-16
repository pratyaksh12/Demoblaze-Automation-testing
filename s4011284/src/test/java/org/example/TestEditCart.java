package org.example;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.inflectra.spiratest.addons.junitextension.SpiraTestCase;
import com.inflectra.spiratest.addons.junitextension.SpiraTestConfiguration;

import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpiraTestConfiguration(
        url = "https://rmit.spiraservice.net/",
        login = "s4011284",
        rssToken = "{B75EC348-64E7-498D-BA08-E06C05079888}",
        projectId = 605
)

public class TestEditCart {
    private static ChromeDriver driver;
    private static String randomname;
    private String actualResults;
    private String expectedResults;

    @BeforeAll
    public static void setUp() {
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

    @SpiraTestCase(testCaseId = 41030)
    @Test
    public void testAddAndDeleteProductInCart(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        driver.findElement(By.linkText("Samsung galaxy s6")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));

        driver.findElement(By.linkText("Add to cart")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));

        driver.findElement(By.linkText("Add to cart")).click();

        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert2 = driver.switchTo().alert();
        alert2.accept();

        driver.findElement(By.linkText("Cart")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"tbodyid\"]/tr/td[2]")));

        int actualResults1 = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"totalp\"]")).getText());
        int expectedResults1 = 720;

//        assertEquals(expectedResults1, actualResults1);
        

        driver.findElement(By.xpath("//*[@id=\"tbodyid\"]/tr[1]/td[4]/a")).click();


        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[@id=\"totalp\"]"), "360"));

        int actualResults2 = Integer.parseInt(driver.findElement(By.xpath("//*[@id=\"totalp\"]")).getText());
        int  expectedResults2 = 360;

//        assertEquals(expectedResults2, actualResults2);
        assertAll(
                () -> assertEquals(expectedResults1, actualResults1),
                () -> assertEquals(expectedResults2, actualResults2)
        );




    }
}
