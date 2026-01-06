package swaglab_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import swaglabs_pages.LoginPage;

public class LoginTest extends BaseClass {
	@Test
	public void LoginSuccessTest() {
		
		
		
		LoginPage lp=new LoginPage();
		lp.FunctionPage("standard_user","secret_sauce");
		
	
		
		WebElement ProductTitle= driver.findElement(By.className("title"));
		Assert.assertEquals(ProductTitle.getText(), "Products");
		
	//driver.quit();
		
		
		
	}

	@Test
	public void FailureTest() {
		
		
		
		LoginPage lp=new LoginPage();
		lp.FunctionPage("standard_user","secret_test");
		
		
		WebElement ErrorMsg= driver.findElement(By.xpath("//h3[@data-test='error']"));
		Assert.assertEquals(ErrorMsg.getText(), "Epic sadface: Username and password do not match any user in this service");
		
		
		
	}
	@Test 
	public void LockedUserLoginFailureTest() {
		
		
		
		LoginPage lp=new LoginPage();
		lp.FunctionPage("locked_out_user","secret_sauce");
		
		
		WebElement ErrorMsg= driver.findElement(By.xpath("//h3[@data-test='error']"));
		Assert.assertEquals(ErrorMsg.getText(), "Epic sadface: Sorry, this user has been locked out.");
		
		

}
}
