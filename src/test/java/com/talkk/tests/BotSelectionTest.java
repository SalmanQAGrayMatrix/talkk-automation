package com.talkk.tests;

import org.testng.annotations.Test;

import com.talkk.BotSelection;

public class BotSelectionTest extends BaseTest {
	
	
	
	@Test(priority = 2)
	public void selection() throws InterruptedException
	{
		
	
	BotSelection botPage = new BotSelection(driver);
	botPage.openDropDown();
	Thread.sleep(2000);
	
	
	botPage.selectbot("MumbaiPort");
	

	
	
	
	
	System.out.println("Bot 'MumbaiPort'selected successfully");
	
	
	
	
	}
	
	
	

}
