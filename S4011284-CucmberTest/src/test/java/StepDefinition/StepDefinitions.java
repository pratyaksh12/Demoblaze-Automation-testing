package StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class StepDefinitions {
    private ChromeDriver driver;
    private String randomizedUsername;
    private WebDriverWait wait;

    @Before
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "/Users/pratyashbasel/Desktop/S4011284-CucmberTest/chromedriver");
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        randomizedUsername = "user_" + UUID.randomUUID().toString().substring(0, 8);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("I am on the DemoBlaze home page")
    public void i_am_on_the_demoblaze_home_page() {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @When("I click on the Sign up button")
    public void i_click_on_the_sign_up_button() {
        WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
        signUpButton.click();
    }

    @When("I enter a unique username and password")
    public void i_enter_a_unique_username_and_password() {
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        usernameField.sendKeys(randomizedUsername);
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        passwordField.sendKeys("password");
    }

    @When("I click on the Sign up submit button")
    public void i_click_on_the_sign_up_submit_button() {
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")));
        submitButton.click();
    }

    @Then("I should see a successful sign up message")
    public void i_should_see_a_successful_sign_up_message() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        assertEquals("Sign up successful.", alertText);
        alert.accept();
    }

    @When("I enter an empty username and a valid password")
    public void i_enter_an_empty_username_and_a_valid_password() {
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        usernameField.sendKeys("");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        passwordField.sendKeys("password");
    }

    @Then("I should see an error message to fill out username and password")
    public void i_should_see_an_error_message_to_fill_out_username_and_password() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        assertEquals("Please fill out Username and Password.", alertText);
        alert.accept();
    }

    @When("I enter a valid username and an empty password")
    public void i_enter_a_valid_username_and_an_empty_password() {
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        usernameField.sendKeys(randomizedUsername);
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        passwordField.sendKeys("");
    }

    @When("I enter an existing username and password")
    public void i_enter_an_existing_username_and_password() {
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        usernameField.sendKeys("pratyaksh");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        passwordField.sendKeys("1234567890");
    }

    @Then("I should see an error message that user already exists")
    public void i_should_see_an_error_message_that_user_already_exists() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        assertEquals("This user already exist.", alertText);
        alert.accept();
    }

    @When("I click on the Log in button")
    public void i_click_on_the_log_in_button() {
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        loginButton.click();
    }

    @When("I enter valid username and password")
    public void i_enter_valid_username_and_password() {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
        signUpButton.click();
        
        WebElement signUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        signUsernameField.sendKeys(randomizedUsername);
        
        WebElement signPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        signPasswordField.sendKeys("password");
        
        WebElement signUpSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")));
        signUpSubmitButton.click();
        
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        loginButton.click();
        
        WebElement loginUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        loginUsernameField.sendKeys(randomizedUsername);
        
        WebElement loginPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        loginPasswordField.sendKeys("password");
    }

    @When("I click on the Log in submit button")
    public void i_click_on_the_log_in_submit_button() {
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")));
        submitButton.click();
    }

    @Then("I should see my username displayed on the page")
    public void i_should_see_my_username_displayed_on_the_page() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        WebElement userElement = driver.findElement(By.id("nameofuser"));
        String displayedText = userElement.getText();
        assertTrue("Expected username '" + randomizedUsername + "' to be displayed, but got: " + displayedText, 
                   displayedText.contains(randomizedUsername));
    }

    @When("I enter valid username and incorrect password")
    public void i_enter_valid_username_and_incorrect_password() {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
        signUpButton.click();
        
        WebElement signUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        signUsernameField.sendKeys(randomizedUsername);
        
        WebElement signPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        signPasswordField.sendKeys("password");
        
        WebElement signUpSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")));
        signUpSubmitButton.click();
        
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        loginButton.click();
        
        WebElement loginUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        loginUsernameField.sendKeys(randomizedUsername);
        
        WebElement loginPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        loginPasswordField.sendKeys("incorrectpassword");
    }

    @Then("I should see an error message that password is wrong")
    public void i_should_see_an_error_message_that_password_is_wrong() {
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        assertEquals("Wrong password.", alertText);
        alert.accept();
    }

    @When("I enter an empty username and a valid password for login")
    public void i_enter_an_empty_username_and_a_valid_password_for_login() {
        WebElement loginUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        loginUsernameField.sendKeys("");
        WebElement loginPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        loginPasswordField.sendKeys("password");
    }

    @When("I enter a valid username and an empty password for login")
    public void i_enter_a_valid_username_and_an_empty_password_for_login() {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
        signUpButton.click();
        
        WebElement signUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        signUsernameField.sendKeys(randomizedUsername);
        
        WebElement signPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        signPasswordField.sendKeys("password");
        
        WebElement signUpSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")));
        signUpSubmitButton.click();
        
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        loginButton.click();
        
        WebElement loginUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        loginUsernameField.sendKeys(randomizedUsername);
        
        WebElement loginPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        loginPasswordField.sendKeys("");
    }

    @Given("I am logged in to DemoBlaze")
    public void i_am_logged_in_to_demoblaze() {
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement signUpButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign up")));
        signUpButton.click();
        
        WebElement signUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-username")));
        signUsernameField.sendKeys(randomizedUsername);
        
        WebElement signPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sign-password")));
        signPasswordField.sendKeys("password");
        
        WebElement signUpSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"signInModal\"]/div/div/div[3]/button[2]")));
        signUpSubmitButton.click();
        
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        driver.get("https://demoblaze.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        
        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Log in")));
        loginButton.click();
        
        WebElement loginUsernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername")));
        loginUsernameField.sendKeys(randomizedUsername);
        
        WebElement loginPasswordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginpassword")));
        loginPasswordField.sendKeys("password");
        
        WebElement loginSubmitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]")));
        loginSubmitButton.click();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout2")));
    }

    @When("I click on the Log out button")
    public void i_click_on_the_log_out_button() {
        WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout2")));
        logoutButton.click();
    }

    @Then("I should see the Sign up button displayed")
    public void i_should_see_the_sign_up_button_displayed() {
        WebElement signUpButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signin2")));
        String displayedText = signUpButton.getText();
        assertTrue("Expected 'Sign up' to be displayed, but got: " + displayedText, 
                   displayedText.contains("Sign up"));
    }
}
