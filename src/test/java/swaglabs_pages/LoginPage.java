package swaglabs_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import swaglab_test.BaseClass;

public class LoginPage {
	WebDriver driver = BaseClass.driver;//declaring static variable in class level
	
		
		//==========================Locators===============================
	@FindBy(xpath="//input[@id='user-name']")	
	WebElement username;
	@FindBy(xpath="//input[@id='password']")
	WebElement password;
	@FindBy(xpath="//input[@id='login-button']")
	WebElement lgnbtn;
	
	
	
	
		
		//==========================================Methods=========================
	public LoginPage() {
		
		PageFactory.initElements(driver, this);
		
	}
	public void FunctionPage(String UserNameVal,String PasswordVal) {
	
	
	username.sendKeys(UserNameVal);
	password.sendKeys(PasswordVal);
	lgnbtn.click();

}
}
