package org.Utilities;

import org.openqa.selenium.WebDriver;

import com.talkk.UniqueID;

public class ReusableMethods {
	
	
	public static void enteringUniqueId(WebDriver driver)
	{
		
		 // Step 1: Navigate to page (⚡ update with actual URL where UniqueID is used)
        driver.get("https://consoleuat.talkk.in/");

        // Step 2: Create page object
        UniqueID uniqueIDPage = new UniqueID(driver);

        // Step 3: Perform actions
        uniqueIDPage.enterUniqueId("talkklite");   // replace with valid Unique ID
        //uniqueIDPage.clickSubmit();

        // Step 4: Validate submission
        //Assert.assertTrue(false);
       //Assert.assertTrue(uniqueIDPage.isUniqueIDSubmitted(), "❌ Unique ID submission failed!");
    }

}
