package com.leafTabs.Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.leafTabs.api.base.BasePage;

public class CreateLeadPage extends BasePage{

	WebDriver driver;
	
	public CreateLeadPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@id='sectionHeaderTitle_leads']")
	private WebElement CreateLead_Label;
	
	@FindBy(xpath="(//input[@name='companyName'])[2]")
	private WebElement CompanyName_textBox;
	
	@FindBy(xpath="(//input[@name='firstName'])[3]")
	private WebElement firstName_textBox;
	
	@FindBy(xpath="(//input[@name='lastName'])[3]")
	private WebElement lastName_textBox;
	
	@FindBy(xpath="//input[@name='submitButton']")
	private WebElement CreateLeadSubmitButton;
	
	@FindBy(xpath="//ul[@class='shortcuts']//a[text()='My Leads']")
	private WebElement MyLeadsButton;
	
	
	public boolean CreateLeadLabelDisplayed() {
		if(CreateLead_Label.isDisplayed()) {
			return true;
		} else {
			System.out.println("Create Lead Page is Not Displayed");
			return false;
		}
	}
	
	public void enterCompanyName(String CName) {
		clearAndType(CompanyName_textBox,CName);
	}
	
	public void enterFirstName(String fname) {
		clearAndType(firstName_textBox,fname);
	}
	
    public void enterLastName(String lname) {
    	clearAndType(lastName_textBox,lname);
    }
	
    public void enterMandatoryDetails(String CompanyName, String fname, String lname) {
    	clearAndType(CompanyName_textBox,CompanyName);
    	clearAndType(firstName_textBox,fname);
    	clearAndType(lastName_textBox,lname);
    }
    
    public void ClickOnCreateLeadSubmitButton() {
    	//CreateLeadSubmitButton.click();
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	js.executeScript("arguments[0].click()",CreateLeadSubmitButton);
    }
   
    public void ClickOnMyLeadsButton() {
    	//MyLeadsButton.click();
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	js.executeScript("arguments[0].click()",MyLeadsButton);
    }
}
