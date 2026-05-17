package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilities.WaitUtil;

public class LoginPage {
	WebDriver driver;
	WaitUtil waitUtil;
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		 waitUtil = new WaitUtil(driver);
	}
	
    By SignInOpt = By.id("nav-link-accountList");
	By SignInBtn = By.className("nav-action-signin-button");
	By email_Field = By.id("ap_email_login");
	By continue_btn = By.className("a-button-input");
	By pwd_Field = By.id("ap_password");
	By signinSubmit = By.id("signInSubmit");
	By errorBox=By.id("auth-error-message-box");
	By errorHeading = By.xpath("//div/h4[text()='There was a problem']");
	By errorText = By.xpath("//div[@id='auth-error-message-box']//div[@class='a-alert-content']");
	
	public void click_sign_in() throws Exception {
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(SignInOpt)).build().perform();
		driver.findElement(SignInBtn).click();
		Thread.sleep(3000);
	}
	
	public void enter_email(String email) throws InterruptedException {
		driver.findElement(email_Field).sendKeys(email);
		Thread.sleep(2000);
	}
	
	public void click_continue() throws InterruptedException {
		driver.findElement(continue_btn).click();
		Thread.sleep(2000);
	}
	
	public void enter_pwd(String pwd) throws InterruptedException {
		driver.findElement(pwd_Field).sendKeys(pwd);
		Thread.sleep(3000);
	}
	
	public void click_signin_button()throws InterruptedException {
		driver.findElement(signinSubmit).click();
		Thread.sleep(3000);
	}
	
	public String validate_ErrorHeading() {
		return driver.findElement(errorHeading).getText();
	}
public WebElement isErrorisDisplayed() {
	return waitUtil.waitForElement(errorBox);
	}
public String validate_ErrorText() {
	return driver.findElement(errorHeading).getText();
}
}

