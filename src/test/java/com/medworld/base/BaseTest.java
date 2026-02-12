package com.medworld.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    protected WebDriver driver;
    private static final Logger logger =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeClass
    public void setup() {
        logger.info("Initializing Chrome Driver via WebDriverManager");
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();
        driver.manage().window().maximize();
       
        logger.info("Browser launched & maximized successfully.");
        driver.get("https://qa.medworldexpo.com/login");
    }

    @AfterClass
    public void teardown() {
        logger.info("Closing browser...");
        if (driver != null) {
            driver.quit();
        }
        logger.info("Browser closed successfully.");
    }
}
