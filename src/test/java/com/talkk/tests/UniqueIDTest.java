package com.talkk.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.talkk.UniqueID;

public class UniqueIDTest extends BaseTest {

    @Test(priority = 1)
    public void testSubmitUniqueId() {
        // Step 1: Navigate to page (⚡ update with actual URL where UniqueID is used)
        driver.get("https://consoleuat.talkk.in/uniqueid");

        // Step 2: Create page object
        UniqueID uniqueIDPage = new UniqueID(driver);

        // Step 3: Perform actions
        uniqueIDPage.enterUniqueId("talkklite");   // replace with valid Unique ID
        //uniqueIDPage.clickSubmit();

        // Step 4: Validate submission
        Assert.assertTrue(false);
       //Assert.assertTrue(uniqueIDPage.isUniqueIDSubmitted(), "❌ Unique ID submission failed!");
    }
}
