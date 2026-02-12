package com.medworld.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class PopupPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final Logger logger =
            LoggerFactory.getLogger(PopupPage.class);

    private By popup = By.xpath("//div[contains(@class,'popup')]");
    private By goToLogin = By.xpath("//button[contains(text(),'Go to Login')]");

    public PopupPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isPopupDisplayed() {
        try {
            logger.info("Checking if popup is displayed");
            wait.until(ExpectedConditions.visibilityOfElementLocated(popup));
            return true;
        } catch (Exception e) {
            logger.error("Popup NOT displayed");
            return false;
        }
    }

    public void clickGoToLogin() {
        logger.info("Clicking Go To Login button on popup");
        wait.until(ExpectedConditions.elementToBeClickable(goToLogin)).click();
    }
}
