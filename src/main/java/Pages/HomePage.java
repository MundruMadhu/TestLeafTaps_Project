package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()='My Account']")
	WebElement MyAccountDropdown;
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement RegisterButton;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement LoginButton;
	
	public void ClickOnMyAccountDropdown(){
		MyAccountDropdown.click();
	}
	
	public void ClickOnRegisterButton(){
		RegisterButton.click();
	}
	
	public void ClickOnLoginButton(){
		LoginButton.click();
	}
}
