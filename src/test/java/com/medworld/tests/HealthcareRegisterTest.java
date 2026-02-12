package com.medworld.tests;

import com.medworld.base.BaseTest;
import com.medworld.pages.AccountTypePage;
import com.medworld.pages.HealthcareRegisterPage;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HealthcareRegisterTest extends BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(HealthcareRegisterTest.class);

    @Test
    public void registerHealthcareProvider() {

        logger.info("===== Starting Healthcare Provider Registration Test =====");

        // STEP 1: Open account type page
        driver.get("https://qa.medworldexpo.com/customer/register");
        logger.info("Opened account type selection page");

        AccountTypePage acc = new AccountTypePage(driver);
        acc.clickHealthcareProvider();
        logger.info("Selected Healthcare Provider account type");

        // STEP 2: Fill Healthcare Provider Form
        HealthcareRegisterPage reg = new HealthcareRegisterPage(driver);

        reg.selectAccountType("Individual");

        String email = "provider" + System.currentTimeMillis() + "@test.com";
        logger.info("Generated email: {}", email);

        reg.enterFirstName("Provider");
        reg.enterEmail(email);
        reg.enterPhone("9876543210");
        reg.enterPassword("Password123!");
        reg.enterConfirmPassword("Password123!");
        reg.checkTerms();
        reg.clickRegister();

        logger.info("Clicked Register button");
        logger.info("===== Healthcare Provider Registration Test Completed =====");
    }
}
