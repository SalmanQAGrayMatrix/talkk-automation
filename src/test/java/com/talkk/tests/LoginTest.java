package com.talkk.tests;


import org.testng.annotations.Test;

import com.talkk.LoginPage;
import com.talkk.UniqueID;

public class LoginTest extends BaseTest {
	
	
	
	

    //@Test(priority=1)
    public void testValidLogin() {
        // Enetring UniqueID
    	UniqueID uniqueIdPage = new UniqueID(driver);
         uniqueIdPage.enterUniqueId("talkklite");
         uniqueIdPage.clickSubmit();
    	
    	
    	
       

        // Step 2: Create page object
        LoginPage loginPage = new LoginPage(driver);

        // Step 3: Perform actions
        loginPage.enterUsername("salman.halai@graymatrix.com");   // replace with real username
        loginPage.enterPassword("Pass@123");   // replace with real password
        loginPage.clickLogin();

        // Step 4: Validate
        //Assert.assertTrue(loginPage.isLoginSuccessful(), "❌ Login failed!");
    }
}
