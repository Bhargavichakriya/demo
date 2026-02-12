package com.medworld.tests;

import com.medworld.base.BaseTest;
import com.medworld.pages.HealthcareRegisterPage;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void registerHealthcareProvider() {

        HealthcareRegisterPage reg = new HealthcareRegisterPage(driver);

        reg.openPage();
        reg.selectAccountType("Individual");
        reg.enterFirstName("TestAuto");
        reg.enterEmail("auto" + System.currentTimeMillis() + "@gmail.com");
        reg.enterPhone("9876543210");
        reg.enterPassword("Password123!");
        reg.enterConfirmPassword("Password123!");
        reg.checkTerms();
        reg.clickRegister();
    }
}
