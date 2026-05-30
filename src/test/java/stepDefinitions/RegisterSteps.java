package stepDefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import Pages.HomePage;
import Pages.RegisterPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterSteps {

	WebDriver driver;
	RegisterPage register=new RegisterPage(driver);
	HomePage home=new HomePage(driver);
	
	@Given("user is in Register Page")
	public void user_is_in_register_page() {
	   home.ClickOnMyAccountDropdown();
	   home.ClickOnRegisterButton();
	}
	@When("User enter valid credentials")
	public void user_enter_valid_credentials(io.cucumber.datatable.DataTable dataTable) {
	 Map<String, String> data=  dataTable.asMap(String.class,String.class);
	 String firstName = data.get("FirstName");
	 String lastName = data.get("LastName");
	 String email = data.get("E-mail");
	 String telephone = data.get("Telephone");
	 String password = data.get("password");
	 String confirmPassword = data.get("passwordconfirm");
	 register.enterMandatoryFields(firstName, lastName, email, telephone, password, confirmPassword);
	}
	@And("clicks on Subscribe radio button")
	public void clicks_on_subscribe_radio_button() {
	    register.clickOnSubscribeYesButton();
	}
	@And("accepts privacy policy checkbox")
	public void accepts_privacy_policy_checkbox() {
	   register.clickOnPrivacyPolicy();
	}
	@And("user clicks on continue button")
	public void user_clicks_on_continue_button() {
	   register.ClickOnContinueButton();
	}
	@Then("User account should be created successful")
	public void user_account_should_be_created_successful() {
	   
	}
}
