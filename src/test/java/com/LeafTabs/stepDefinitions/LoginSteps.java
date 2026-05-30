package com.LeafTabs.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.LeafTabs.Hooks.Hooks;
import com.leafTabs.Pages.HomePage;
import com.leafTabs.Pages.LoginPage;
import io.cucumber.java.en.*;

public class LoginSteps {
	
	WebDriver driver=Hooks.driver;
	LoginPage login;
	HomePage homePage;
	
	public LoginSteps() {
		login=new LoginPage(driver);
		homePage=new HomePage(driver);
	}
	
	@Given("User Enter a Valid username {string} and Valid Password {string}")
	public void user_enter_a_valid_username_and_valid_password(String username, String password) {
	  login.LoginWithCredentials(username, password);
	}

	@When("Click on Login button")
	public void click_on_login_button() {
	    login.ClickOnLoginButton();
	}

	@Then("User Navigates to HomePage")
	public void user_navigates_to_home_page() {
	    Assert.assertTrue(homePage.VerifyHomePageIsDisplayed(),"Login Sucessfull");
	}

	@Given("User Enter Invalid username {string} Invalid password {string}")
	public void user_enter_invalid_username_invalid_password(String username, String password) {
	    login.LoginWithCredentials(username, password);
	}

	@Then("System should an error message {string}")
	public void system_should_an_error_message(String message) {
	   Assert.assertEquals(login.LoginWithInvalidCredentialsMessage(),message,"Login Sucessfull With Invalid Data");
	}

	@Then("System should displays Mandatory Field error message {string}")
	public void system_should_displays_Mandatory_Field_error_message(String expectedMessage) {
         Assert.assertEquals(login.getMandatoryFieldErrorMessage(), expectedMessage);
	}
}