package com.talkk;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BotSelection {
	WebDriver driver;
	
	//Constructor
	public BotSelection(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	//Locators
	@FindBy(xpath = "//div[@class = \"bot-listing__center_botlist\"]")
	private WebElement dropdown;
	
	
	@FindBy(xpath = "//div[contains(@class,'bot-listing__center_botlist')]//p[contains(@class,'bot-listing__name')]")
	private List<WebElement> botOptions;

	 
	 
	 //Actions
	 public  void openDropDown()
	 {
		 dropdown.click();
		 
	 }
	 
	 public void selectbot(String MumbaiPort ) throws InterruptedException
	 {
		 
		 
		 boolean found = false;
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOfAllElements(botOptions));
	        for (WebElement bot : botOptions) {
	            String name = bot.getText().trim();
	            if (name.equalsIgnoreCase(MumbaiPort)) {
	                js.executeScript("arguments[0].click();", bot);
	                System.out.println("✅ Bot '" + MumbaiPort + "' clicked successfully!");
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("❌ Bot '" + MumbaiPort + "' not found in the dropdown!");
	        }
	    }
	}
		 