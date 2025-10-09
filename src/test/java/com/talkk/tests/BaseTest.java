package com.talkk.tests;





import java.time.Duration;

//import org.Utilities.Generic_Method;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.talkk.LoginPage;
import com.talkk.UniqueID;

public class BaseTest {
   protected  WebDriver driver;

    @BeforeClass
    public void setUp() {
        // You can replace with ConfigReader.get("browser") later
    	 driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         driver.get("https://consoleuat.talkk.in/");
    
    
    UniqueID uniqueIdPage = new UniqueID(driver);
    uniqueIdPage.enterUniqueId("talkklite");
    uniqueIdPage.clickSubmit();
	
	
	
  

   // Step 2: Create page object
   LoginPage loginPage = new LoginPage(driver);

   // Step 3: Perform actions
   loginPage.enterUsername("salman.halai@graymatrix.com");   // replace with real username
   loginPage.enterPassword("Pass@123");   // replace with real password
   loginPage.clickLogin();
   
   System.out.println("Logged in Successfully");
    }
    
    
    

	
	  @AfterClass
	  public void tearDown()
    { 
    	if (driver != null)
    	{ 
    		driver.quit();
	  }
}
	 
}

