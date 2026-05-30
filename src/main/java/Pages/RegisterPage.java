package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
   WebDriver driver;
   
   public RegisterPage(WebDriver driver)
   {
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
   }
   
   
   @FindBy(xpath="//input[@name='firstname']")
   WebElement firstName;
   
   @FindBy(xpath="//input[@name='lastname']")
   WebElement lastName;
   
   @FindBy(xpath="//input[@name='email']")
   WebElement email;
   
   @FindBy(xpath="//input[@name='telephone']")
   WebElement telephone;
   
   @FindBy(xpath="//input[@name='password']")
   WebElement password;
   
   @FindBy(xpath="//input[@name='confirm']")
   WebElement confirmPassword;
   
   @FindBy(xpath="//input[@name='newsletter'])[1]")
   WebElement Subscribe_Yes_RadioButton;
   
   @FindBy(xpath="//input[@name='newsletter'])[2]")
   WebElement Subscribe_No_RadioButton;
   
   @FindBy(xpath="//input[@name='agree']")
   WebElement privacy_policy_checkButton;
   
   @FindBy(xpath="//input[@value='Continue']")
   WebElement Continue_Button;
   
   
   public void enterfirstName(String fname){
	   firstName.sendKeys(fname);
   }
   
   public void enterLastName(String lname){
	   lastName.sendKeys(lname);
   }
   
   public void enterEmail(String Email){
	  email.sendKeys(Email);
   }
   
   public void enterTelephone(String telephoneNumber){
	   telephone.sendKeys(telephoneNumber);
   }
   
   public void enterPassword(String Password){
	   password.sendKeys(Password);
   }
   
   public void enterConfirmPassword(String ConfirmationPassword){
	   confirmPassword.sendKeys(ConfirmationPassword);
   }
   
   public void clickOnSubscribeYesButton(){
	   Subscribe_Yes_RadioButton.click();  
   }
   
   public void clickOnSubscribeNoButton(){
	   Subscribe_No_RadioButton.click();
   }
   
   public void clickOnPrivacyPolicy(){
	   privacy_policy_checkButton.click();
   }
   
   public void ClickOnContinueButton(){
	   Continue_Button.click();
   }
   
   public void enterMandatoryFields(String fname, String lname, String Email, String Telephone, String Password, String ConfirmPassword){
	   firstName.sendKeys(fname);
	   lastName.sendKeys(lname);
	   email.sendKeys(Email);
	   telephone.sendKeys(Telephone);
	   password.sendKeys(Password);
	   confirmPassword.sendKeys(ConfirmPassword);   
   }
} 
   
   
  
   