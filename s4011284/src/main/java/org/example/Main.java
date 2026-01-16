package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/SeliniumInegrationWithIntelliJ/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com.au");

        WebElement element = driver.findElement(By.linkText("Sign in"));

        element.click();
    }
}