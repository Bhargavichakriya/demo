package com.medworld.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class HealthcareRegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final Logger logger =
            LoggerFactory.getLogger(HealthcareRegisterPage.class);

    private By accountType = By.cssSelector("select[formcontrolname='accountType']");
    private By firstName = By.cssSelector("input[placeholder='Enter First Name']");
    private By enterLastName = By.cssSelector("input[placeholder='Enter Last Name']");
    private By email = By.cssSelector("input[formcontrolname='email']");
    private By phone = By.cssSelector("input[formcontrolname='phone']");
    private By password = By.cssSelector("input[formcontrolname='password']");
    private By confirmPassword = By.cssSelector("input[formcontrolname='confirmPassword']");
    private By terms = By.cssSelector("input[formcontrolname='terms']");
    private By registerButton =
            By.xpath("//button[contains(normalize-space(),'Register')]");

    public HealthcareRegisterPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void openPage() {
        logger.info("Opening Healthcare Provider Registration page");
        driver.get("https://qa.medworldexpo.com/customer/register");
    }

    public void selectAccountType(String type) {
        logger.info("Selecting account type: {}", type);
        wait.until(ExpectedConditions.visibilityOfElementLocated(accountType))
                .sendKeys(type);
    }

    public void enterFirstName(String fn) {
        logger.info("Entering first name: {}", fn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fn);
    }
    public void enterLastName(String string) {
		// TODO Auto-generated method stub
		
	}
    public void enterEmail(String em) {
        logger.info("Entering email: {}", em);
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(em);
    }

    public void enterPhone(String ph) {
        logger.info("Entering phone: {}", ph);
        wait.until(ExpectedConditions.visibilityOfElementLocated(phone)).sendKeys(ph);
    }

    public void enterPassword(String pw) {
        logger.info("Entering password: *****");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pw);
    }

    public void enterConfirmPassword(String cpw) {
        logger.info("Entering confirm password: *****");
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword)).sendKeys(cpw);
    }

    public void checkTerms() {
        logger.info("Checking terms and conditions");
        wait.until(ExpectedConditions.elementToBeClickable(terms)).click();
    }

    public void clickRegister() {
        logger.info("Clicking Register button");
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

	
}
