package swaglabs_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import swaglab_test.BaseClass;

public class ProductsPage {
WebDriver driver = BaseClass.driver;
	
	
	//============ Locators ==============
	
	@FindBy(xpath = "//a[@data-test='shopping-cart-link']")
	WebElement CartIcon;
	
	
	//============= Methods ===============
	
	public ProductsPage() {
		
		PageFactory.initElements(driver, this);
	}
	
	
	public void AddToCart(String ProductName) {
		
		//String ProductXapth = "//div[text()='" + ProductName + "']//following::button[1]";
		
		String ProductXapth = "(//button[contains(.,'Add to cart')])[1]";
		
		
		
		

		WebElement AddToCart = driver.findElement(By.xpath(ProductXapth));
		AddToCart.click();
		
		WebElement CLickcaricon=driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']"));
		CLickcaricon.click();
		
		
	
		WebElement CartItem= driver.findElement(By.className("inventory_item_name"));
			Assert.assertEquals(CartItem.getText(), "Sauce Labs Backpack");
		}
	}






