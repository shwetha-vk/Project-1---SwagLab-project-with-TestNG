package swaglab_test;

import org.testng.annotations.Test;

import swaglabs_pages.LoginPage;
import swaglabs_pages.ProductsPage;

 public class ProductsTest extends BaseClass {
	@Test
	public void AddtoCart() {
		LoginPage lp= new LoginPage();
		lp.FunctionPage("standard_user", "secret_sauce");
		
		ProductsPage pp=new ProductsPage();
		pp.AddToCart("Lab Bolt T-shirt");
		
		
		
;
		}

}
