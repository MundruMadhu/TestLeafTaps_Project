package com.leafTabs.Pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.leafTabs.api.base.BasePage;

public class HomePage extends BasePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@id='form']/h2")
	private WebElement Welcome_Label;
	
	@FindBy(xpath="//div[@id='label']/a")
	private static WebElement CRMSFA_Link;
	
	
	
	public boolean VerifyHomePageIsDisplayed() {
		if(Welcome_Label.isDisplayed()) {
			return true;
		}
		else {
			System.out.println("Login is not Sucessfull");
			return false;
		}
	}
	
	public static void ClickOnCRMSFALink() {
		try {
			CRMSFA_Link.click();
		} catch (NoSuchElementException e) {
			System.out.println("Element is Not Located");
		}
	}
	
	
	
}
