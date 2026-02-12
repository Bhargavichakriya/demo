package com.medworld.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import org.slf4j.Logger;
import com.medworld.base.Log;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final Logger logger = Log.getLogger(LoginPage.class);

    // ---------- LOCATORS ----------
    private By email = By.cssSelector("input[formcontrolname='email']");
    private By password = By.cssSelector("input[formcontrolname='password']");
    private By loginButton = By.xpath("//button[contains(normalize-space(),'Login')]");

    // profile / logout
    private By profileMenu = By.xpath("//img[@alt='Profile']");
    private By logoutLink = By.xpath("//a[normalize-space()='Logout']");
    private By logoutConfirmButton = By.xpath("//button[normalize-space()='Yes, Logout']");

    // login success indicator
    private By loginSuccessIndicator = By.xpath("//img[@alt='Profile']");
    private By verificationWarning = By.xpath("//span[contains(text(),'Confirm your user account')]");
    private By invalidCredentials = By.xpath("//*[contains(text(),'Invalid credentials') or contains(text(),'Please try again')]");

    // ---------- CONSTRUCTOR ----------
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void goLoginPage() {
        logger.info("Navigating to login page...");
        driver.get("https://qa.medworldexpo.com/customer/login");
    }


    // ---------- ACTIONS ----------
    public void enterEmail(String e) {
        logger.info("Entering email: {}", e);
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(e);
    }

    public void enterPassword(String p) {
        logger.info("Entering password: *****");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(p);
    }

    public void clickLogin() {
        logger.info("Clicking Login button...");
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    // ---------- PROFILE & LOGOUT ----------
    public void openProfileMenu() {
        logger.info("Opening profile menu...");
        wait.until(ExpectedConditions.elementToBeClickable(profileMenu)).click();
    }

    public void clickLogout() {
        logger.info("Clicking Logout button...");
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public void confirmLogout() {
        logger.info("Confirming logout...");
        wait.until(ExpectedConditions.elementToBeClickable(logoutConfirmButton)).click();
    }

    // ---------- VALIDATION ----------
    public boolean isLoginSuccess() {
        logger.info("Checking login success...");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginSuccessIndicator));
            return true;
        } catch (Exception e) {
            logger.error("Login failed – Profile icon NOT found!");
            return false;
        }
    }
    public boolean isVerificationWarningVisible() {
        logger.info("Checking verification warning...");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(verificationWarning));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isInvalidCredentialsVisible() {
        logger.info("Checking invalid credentials warning...");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(invalidCredentials));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
}
