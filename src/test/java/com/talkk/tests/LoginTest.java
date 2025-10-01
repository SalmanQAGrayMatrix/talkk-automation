package com.talkk.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.talkk.LoginPage;

public class LoginTest extends BaseTest {

    @Test(priority=2)
    public void testValidLogin() {
        // Step 1: Navigate to login page
        driver.get("https://consoleuat.talkk.in/");

        // Step 2: Create page object
        LoginPage loginPage = new LoginPage(driver);

        // Step 3: Perform actions
        loginPage.enterUsername("yourUsername");   // replace with real username
        loginPage.enterPassword("yourPassword");   // replace with real password
        loginPage.clickLogin();

        // Step 4: Validate
        //Assert.assertTrue(loginPage.isLoginSuccessful(), "❌ Login failed!");
    }
}
