 package com.medworld.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.medworld.base.BaseTest;
import com.medworld.pages.HealthcareRegisterPage;
import com.medworld.pages.LoginPage;
import com.medworld.pages.PopupPage;

public class EndToEndRegisterAndLoginTest extends BaseTest {

    private static final Logger Logger =
            LoggerFactory.getLogger(EndToEndRegisterAndLoginTest.class);

    @Test
    public void registerHealthcareAndLogin() {

        Logger.info("===== Starting End-to-End Registration + Login Test =====");

        // Generate dynamic email
        String email = "auto" + System.currentTimeMillis() + "@gmail.com";
        String password = "Password123!";
        Logger.info("Using unique email for this test: {}", email);

        // -------------------- REGISTRATION --------------------
        HealthcareRegisterPage reg = new HealthcareRegisterPage(driver);
        reg.openPage();

        reg.selectAccountType("Individual");
        reg.enterFirstName("TestUser");
        reg.enterLastName("Automation");
        reg.enterEmail(email);
        reg.enterPhone("9876543210");
        reg.enterPassword(password);
        reg.enterConfirmPassword(password);
        reg.checkTerms();
        reg.clickRegister();

        Logger.info("Registration form successfully submitted.");

        // -------------------- POPUP --------------------
        PopupPage popup = new PopupPage(driver);

        Logger.info("Checking for success popup...");
        boolean isPopupVisible = popup.isPopupDisplayed();
        Assert.assertTrue(isPopupVisible, "Registration popup NOT displayed!");
        Logger.info("Popup displayed successfully!");

        popup.clickGoToLogin();
        Logger.info("Clicked 'Go To Login' button");

        // -------------------- LOGIN --------------------
        LoginPage login = new LoginPage(driver);

        login.goLoginPage();                // <-- FIXED HERE
        login.enterEmail(email);            // dynamic email from register
        login.enterPassword(password);      // same password
        login.clickLogin();

        boolean isLoginSuccess = login.isLoginSuccess();
        Assert.assertTrue(isLoginSuccess, "Login after registration FAILED!");

        Logger.info("===== End-to-End Registration + Login Test Completed =====");
    }
}
