package com.leafTabs.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.leafTabs.api.base.BasePage;

public class LoginPage extends BasePage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	private WebElement userName_textBox;

	@FindBy(id = "password")
	private WebElement Password_textBox;

	@FindBy(xpath = "//input[@value='Login']")
	private WebElement Login_Button;

	@FindBy(xpath = "//div[@id='errorDiv']")
	private WebElement InvalidLoginError_Label;

	@FindBy(xpath = "//div[@id='errorDiv']")
	private WebElement MandatoryFieldsError_label; 

	@FindBy(xpath = "//div[@id='errorDiv']/p/following-sibling::p")
	private WebElement PassWordNotFound_label;

	@FindBy(xpath = "//div[@id='errorDiv']//p[contains(text(),'User not found.')]")
	private WebElement UserNotFound_label;

	public void enterUserName(String username) {
		clearAndType(userName_textBox, username);
	}

	public void enterPassword(String password) {
		clearAndType(Password_textBox, password);
	}

	public void LoginWithCredentials(String username, String password) {
		clearAndType(userName_textBox, username);
		clearAndType(Password_textBox, password);
	}

	public void ClickOnLoginButton() {
		click(Login_Button);
	}

	public String LoginWithInvalidCredentialsMessage() {
		//if (InvalidLoginError_Label.isDisplayed()) {
		    if(verifyDisplayed(InvalidLoginError_Label)==true) {
			//return InvalidLoginError_Label.getText().replace("The Following Errors Occurred:", "").trim();
			return getElementText(InvalidLoginError_Label).replace("The Following Errors Occurred:", "").trim();
		} else {
			throw new RuntimeException("Invalid login error message not displayed");
		}
	}

	public String getMandatoryFieldErrorMessage() {
	    //String errorText=MandatoryFieldsError_label.getText();
	    //return errorText .replace("The Following Errors Occurred:", "").replace("\n", " ").trim();
	   return getElementText(MandatoryFieldsError_label).replace("The Following Errors Occurred:", "").replace("\n", " ").trim();
	}
	
	public boolean PassWordNotFound() {
		if (PassWordNotFound_label.isDisplayed()) {
			return true;
		} else {
			System.out.println("Password Not found Exception");
			return false;
		}
	}

	public boolean UserNotFound() {
		if (UserNotFound_label.isDisplayed()) {
			return true;
		} else {
			System.out.println("UserName Entered Login Sucessfull");
			return false;
		}
	}
}
