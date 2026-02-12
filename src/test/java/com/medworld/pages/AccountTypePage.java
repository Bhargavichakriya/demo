package com.medworld.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Duration;

public class AccountTypePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final Logger logger =
            LoggerFactory.getLogger(AccountTypePage.class);

    private By individual = By.xpath("//div[contains(text(),'Individual')]");
    private By distributor = By.xpath("//div[contains(text(),'Distributor')]");
    private By manufacturer = By.xpath("//div[contains(text(),'Manufacturer')]");
    private By healthcareProvider = By.xpath("//div[contains(text(),'Healthcare Provider')]");

    public AccountTypePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void safeClick(By locator) {
        try {
            logger.info("Clicking on account type: {}", locator.toString());
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        } catch (Exception e) {
            logger.error("Error clicking account type {}", locator, e);
        }
    }

    public void clickIndividual() {
        safeClick(individual);
    }

    public void clickDistributor() {
        safeClick(distributor);
    }

    public void clickManufacturer() {
        safeClick(manufacturer);
    }

    public void clickHealthcareProvider() {
        safeClick(healthcareProvider);
    }
}
