package org.Utilities;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import dev.failsafe.internal.util.Durations;

public class Generic_Method {
	
	
	public static void LaunchingBrowser(WebDriver  driver , String browserName , String Url)
	{
		if(browserName.equalsIgnoreCase("Chrome"))
		{
			 driver = new ChromeDriver();
		}
		
		
		if(browserName.equalsIgnoreCase("Firefox"))
		{
			 driver = new FirefoxDriver();
		}
		
		if(browserName.equalsIgnoreCase("Edge"))
		{
			 driver = new EdgeDriver();
		}
		
		
		driver.get(Url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
	}
	
	
	

}
