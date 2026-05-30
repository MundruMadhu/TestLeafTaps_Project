package com.leafTabs.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyLeadsPage {

	WebDriver driver;

	public MyLeadsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@id='ext-gen422']")
	private WebElement Next_Records_button;

	@FindBy(xpath = "//div[@class='x-grid3-cell-inner x-grid3-col-partyId']/a")
	private WebElement leadId;

	@FindBy(xpath = "//div[@class='x-grid3-cell-inner x-grid3-col-firstName']")
	private WebElement firstName;

	@FindBy(xpath = "//div[@class='x-grid3-cell-inner x-grid3-col-lastName']")
	private WebElement lastName;

	public void ClickOnRecordsButton() {
		Next_Records_button.click();
	}
	
	public boolean verifyLeadDetailsDisplayed() {
        return leadId.isDisplayed()&& firstName.isDisplayed()&& lastName.isDisplayed();
    }
}
