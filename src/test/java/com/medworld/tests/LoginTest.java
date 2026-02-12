package com.medworld.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.slf4j.Logger;
import com.medworld.base.BaseTest;
import com.medworld.base.Log;
import com.medworld.pages.LoginPage;
import com.medworld.utils.ExcelUtils;

public class LoginTest extends BaseTest {

    private static final Logger logger = Log.getLogger(LoginTest.class);

    // ------------------------ DataProvider ------------------------
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        String filePath = System.getProperty("user.dir") + "/testdata/credentials.xlsx";

        System.out.println("Resolved path = " + filePath);
        

        return ExcelUtils.getExcelData(filePath, "credentials");
    }



    // ------------------------ SINGLE DATA-DRIVEN TEST ------------------------
    @Test(dataProvider = "loginData")
    public void loginTest(String testCase, String email, String password, String expectedResult) {

        logger.info("===== Running Test: {} =====", testCase);

        LoginPage login = new LoginPage(driver);

        // Enter credentials from Excel
        login.enterEmail(email);
        login.enterPassword(password);
        login.clickLogin();

        boolean actual = false;

        switch (expectedResult.toLowerCase()) {

            case "success":
                actual = login.isLoginSuccess();
                Assert.assertTrue(actual, "Valid login FAILED!");

                // Logout steps for valid login
                login.openProfileMenu();
                login.clickLogout();
                login.confirmLogout();
                break;

            case "unverified":
                actual = login.isVerificationWarningVisible();
                Assert.assertTrue(actual, "Expected verification message NOT visible!");
                break;

            case "invalid":
                actual = login.isInvalidCredentialsVisible();
                Assert.assertTrue(actual, "Invalid credentials message NOT visible!");
                break;

            default:
                throw new IllegalArgumentException("Unknown expectedResult: " + expectedResult);
        }

        logger.info("===== Completed Test: {} =====", testCase);
    }
}
