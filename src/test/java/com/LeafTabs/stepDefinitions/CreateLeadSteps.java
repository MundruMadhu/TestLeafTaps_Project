package com.LeafTabs.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import com.LeafTabs.Hooks.Hooks;
import com.leafTabs.Pages.CreateLeadPage;
import com.leafTabs.Pages.HomePage;
import com.leafTabs.Pages.LoginPage;
import com.leafTabs.Pages.MyHomePage;
import com.leafTabs.Pages.MyLeadsPage;
import com.leafTabs.Pages.ViewLeadPage;

import io.cucumber.java.en.*;

public class CreateLeadSteps {
	WebDriver driver=Hooks.driver;
	LoginPage login;
	HomePage homePage;
	MyHomePage myHomePage;
	CreateLeadPage lead;
	ViewLeadPage viewLead;
	MyLeadsPage myLeads;
	
	public CreateLeadSteps() {
		login=new LoginPage(driver);
		homePage=new HomePage(driver);
		myHomePage=new MyHomePage(driver);
		lead=new CreateLeadPage(driver);
		viewLead=new ViewLeadPage(driver); 
		myLeads=new MyLeadsPage(driver);
	}
	
	@Given("User is in LeafTaps Login Page {string} {string}")
	public void user_is_in_leaf_taps_login_page(String username, String password) {
	    login.LoginWithCredentials(username, password);
	    login.ClickOnLoginButton();
	}

	@When("Click on CRM\\/SFA link")
	public void click_on_crm_sfa_link() {
	    HomePage.ClickOnCRMSFALink();
	}

	@Then("User Should Navigates to My Home Page")
	public void user_should_navigates_to_my_home_page() {
	    Assert.assertTrue(myHomePage.MyHomePageIsDisplayed());
	}

	@When("Click on Create Lead button")
	public void click_on_create_lead_button() {
	   myHomePage.ClickOnCreateLeadButton();
	}

	@Then("Verify User Navigates to Create Lead Page")
	public void verify_user_navigates_to_create_lead_page() {
		Assert.assertTrue(lead.CreateLeadLabelDisplayed());
	}

	@And("Enter Details at Mandatory Fields {string} {string} {string}")
	public void enter_details_at_mandatory_fields(String CompanyName, String FirstName, String LastName){
	   lead.enterMandatoryDetails(CompanyName, FirstName, LastName);
	}
	
	@When("Click on Create Lead submit button")
	public void click_on_create_lead_submit_button() {
	   lead.ClickOnCreateLeadSubmitButton();
	}

	@Then("Verify User Navigates to View Lead Page")
	public void verify_user_navigates_to_view_lead_page() {
	    Assert.assertTrue(viewLead.viewLeadPageIsDisplayed());
	}
	
	@Then("Verify System Should display Entered of Create Lead Mandatory Details  {string}")
	public void verify_system_should_display_entered_of_create_lead_mandatory_details(String firstName) {
		Assert.assertEquals(viewLead.getFirstName(),firstName);
	}

	@When("User Click on My Leads button")
	public void user_click_on_my_leads_button() {
		lead.ClickOnMyLeadsButton();
	}

	@And("Click On NextPage button")
	public void click_on_next_page_button() {
	    myLeads.ClickOnRecordsButton();
	}

	@Then("Verify System Should display Mandatory Details at MyLeads Page")
	public void verify_system_should_display_mandatory_details_at_my_leads_page() {
		Assert.assertTrue(myLeads.verifyLeadDetailsDisplayed());
	}	
}
