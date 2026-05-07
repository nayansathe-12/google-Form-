package demo;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import demo.wrappers.Wrappers;

/**
 * TestCases class contains the end-to-end automation
 * flow for filling and submitting the Google Form.
 */
public class TestCases {

    // ChromeDriver instance used to control the browser
    ChromeDriver driver;

    // Wrapper object to reuse common Selenium actions
    Wrappers wrappers = new Wrappers();

    /**
     * testCase01 automates the complete Google Form submission
     * including text fields, radio buttons, dropdowns, date, and time.
     */
    @Test
    public void testCase01() throws InterruptedException {

        // Explicit wait to handle dynamic elements
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Navigate to the Google Form URL
        driver.get(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        // Wait for the page to load completely
        Thread.sleep(4000);

        // Enter candidate name
        wrappers.enterName(driver, "Crio Learner");

        // Enter motivation message with timestamp
        wrappers.entermsgWithTime(driver, "I want to be the best QA Engineer!");

        // Select experience range radio button
        wrappers.selectExperience(driver, "0 - 2");

        // Select multiple subjects from checkboxes
        List<String> subjectsTobeSelected = List.of("Java", "Selenium", "TestNG");
        wrappers.selectSubjects(driver, subjectsTobeSelected);

        // Select salutation from dropdown
        wrappers.selectAdress(driver, "Mrs");

        // Select date as current date minus given days
        wrappers.selectDate(driver, 7);

        // Set hour and minute values
        wrappers.setTime(driver, "07", "30");

        // Log successful form filling
        System.out.println("Form Successfully filled");

        // Click on Submit button
        WebElement submitBtn = driver.findElement(By.xpath("//span[text()='Submit']"));
        wrappers.clickOnBtn(driver, submitBtn);

        // Wait for success message after submission
        WebElement successMsg = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='vHW8K']"))
        );

        // Print success confirmation message
        System.out.println(successMsg.getText());
    }

    /**
     * Initializes Chrome browser with logging
     * before executing test cases.
     */
    
    @BeforeTest(alwaysRun = true)
    public void startBrowser() {
        // 1. REMOVE or COMMENT OUT any System.setProperty line
        // System.setProperty("webdriver.chrome.driver", ""); 
    
        ChromeOptions options = new ChromeOptions();
        
        // 2. Explicitly point to the Chrome binary location
        options.setBinary("/usr/bin/google-chrome");
    
        // 3. Keep the essential flags for the Linux environment
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");
    
        // 4. Initialize driver (Selenium Manager will now fetch the correct 132 driver)
        driver = new ChromeDriver(options);
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    

    /**
     * Closes the browser after test execution
     * to release system resources.
     */
    @AfterTest
    public void endTest() throws InterruptedException {

        // Wait before closing browser
        Thread.sleep(3000);

        if (driver != null) {
            driver.quit();
        }
    }
}