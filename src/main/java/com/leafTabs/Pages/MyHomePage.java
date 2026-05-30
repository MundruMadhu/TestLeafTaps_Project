package com.leafTabs.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyHomePage {
	
	WebDriver driver;
	
	public MyHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@id='sectionHeaderTitle_myHome']")
	private WebElement MyHomePage;
	
	@FindBy(xpath="//ul[@class='shortcuts']//a[text()='Create Lead']")
	private WebElement CreateLead_button;
	
	public boolean MyHomePageIsDisplayed() {
		try {
			if(MyHomePage.isDisplayed()) {
				return true;
			}
		} catch (Exception e) {
			System.out.println("My Home Page is Not Displayed");
		}
		return false;
	}
	
	public void ClickOnCreateLeadButton() {
		//CreateLead_button.click();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()",CreateLead_button);
	}
	
	
	

}
