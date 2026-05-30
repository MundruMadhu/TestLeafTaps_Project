package com.leafTabs.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ViewLeadPage {

	WebDriver driver;
	
	public ViewLeadPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@id='sectionHeaderTitle_leads']")
	private WebElement ViewLeadPage;

    @FindBy(id = "viewLead_companyName_sp")
    private WebElement companyNameLabel;

    @FindBy(id = "viewLead_firstName_sp")
    private WebElement firstNameLabel;

    @FindBy(id = "viewLead_lastName_sp")
    private WebElement lastNameLabel;
	
	public boolean viewLeadPageIsDisplayed() {
		if(ViewLeadPage.isDisplayed()) {
			return true;
		}else {
			System.out.println("Page is not displayed");
			return false;
		}
	}
	
	public String getCompanyName() {
        return companyNameLabel.getText();
    }

    public String getFirstName() {
        return firstNameLabel.getText();
    }

    public String getLastName() {
        return lastNameLabel.getText();
    }
	
}
