package stepDefinitions;

import org.testng.Assert;

import base.BaseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPage;

public class AmazonLoginSteps extends BaseClass {
	LoginPage lp;
	@Given("user navigates to Amazon homepage")
public void navigate_to_amazon() {
		lp=new LoginPage(driver);
		System.out.println("navigated successfully");
	}
	
	
	@When ("user clicks on sign in button")
	public void click_sign_in() throws Exception {
	lp.click_sign_in();
		System.out.println("clicked sigin");
	}
	
	@And ("user enters email {string}")
	public void enter_email(String email) throws Exception {
		lp.enter_email(email);
		System.out.println(email);
	}
	
	@And ("clicks continue")
	public void click_continue() throws Exception {
		lp.click_continue();
		System.out.println("Continue button clicked");
	}
	
	@And ("enter password {string}")
	public void enter_pwd(String pwd) throws Exception {
		lp.enter_pwd(pwd);
		System.out.println(pwd);
	}
	@And ("clicks signin")
	public void click_signin_button() throws Exception {
		lp.click_signin_button();
	}
	
	@Then ("error message should be displayed")
	public void validated_error() {
		Assert.assertTrue(lp.isErrorisDisplayed().isDisplayed(),"error box is not displayed");
		System.out.println("validated error");
		
	String message=	lp.validate_ErrorText();
		String heading = lp.validate_ErrorHeading();
		
		Assert.assertEquals(heading, "There was a problem");
		Assert.assertEquals(message, "Your password is incorrect");
	}
}
