package com.LeafTabs.utils;

import java.time.Duration;
import java.util.logging.LogManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.cucumber.core.logging.Logger;

public class BrowserFactory extends Property implements LoggerClass 
{
	public static WebDriver driver;
	
	public WebDriver initializeDriver(String browserName)
	{
		log().info("Properties are Loaded");
		loadEnvProperties();
		log().info("Browser Launched");
		switch(browserName.toLowerCase())
		{
		case"chrome":
			driver=new ChromeDriver();
			break;
			
		case"firefox":
			driver=new FirefoxDriver();
			break;
			
		case"internetexplorer":
			driver=new InternetExplorerDriver();
			break;
		
		case"edge":
			driver=new EdgeDriver();
			break;
			
		default:
			System.out.println("Drivers are not available");	
		}
		log().info("Launch the URL");
		driver.get(prop.getProperty("URL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
	}
	
	public static WebDriver getDriver() {
		return driver;
	}
}
