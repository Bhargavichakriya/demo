package com.medworld.pages;

import com.medworld.base.Log;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import org.slf4j.Logger;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = Log.getLogger(RegisterPage.class);

    private final By salutation = By.cssSelector("select[formcontrolname='salutation']");
    private final By firstName = By.cssSelector("input[placeholder='Enter First Name']");
    private final By lastName = By.cssSelector("input[placeholder='Enter Last Name']");
    private final By email = By.cssSelector("input[formcontrolname='email']");
    private final By phone = By.cssSelector("input[formcontrolname='phone']");
    private final By company = By.cssSelector("input[formcontrolname='companyName']");
    private final By website = By.cssSelector("input[formcontrolname='website']");
    private final By password = By.cssSelector("input[formcontrolname='password']");
    private final By confirmPassword = By.cssSelector("input[formcontrolname='confirmPassword']");
    private final By terms = By.cssSelector("input[formcontrolname='terms']");
    private final By registerButton = By.xpath("//button[contains(normalize-space(),'Register')]");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void selectSalutation(String s) {
        logger.info("Selecting salutation: {}", s);
        WebElement sel = wait.until(ExpectedConditions.visibilityOfElementLocated(salutation));
        new Select(sel).selectByVisibleText(s);
    }

    public void enterFirstName(String fn) {
        logger.info("Entering first name: {}", fn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fn);
    }

    public void enterLastName(String ln) {
        logger.info("Entering last name: {}", ln);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(ln);
    }

    public void enterEmail(String em) {
        logger.info("Entering email: {}", em);
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(em);
    }

    public void enterPhone(String p) {
        logger.info("Entering phone: {}", p);
        wait.until(ExpectedConditions.visibilityOfElementLocated(phone)).sendKeys(p);
    }

    public void enterCompanyName(String c) {
        logger.info("Entering company: {}", c);
        wait.until(ExpectedConditions.visibilityOfElementLocated(company)).sendKeys(c);
    }

    public void enterWebsite(String w) {
        logger.info("Entering website: {}", w);
        wait.until(ExpectedConditions.visibilityOfElementLocated(website)).sendKeys(w);
    }

    public void enterPassword(String p) {
        logger.info("Entering password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(p);
    }

    public void enterConfirmPassword(String p) {
        logger.info("Entering confirm password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword)).sendKeys(p);
    }

    public void checkTerms() {
        logger.info("Checking terms checkbox");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(terms));
        if (!el.isSelected()) el.click();
    }

    public void clickRegister() {
        logger.info("Clicking Register");
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }
}
