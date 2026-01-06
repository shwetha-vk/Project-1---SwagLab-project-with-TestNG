package testng;

import org.testng.annotations.Test;

public class AnnotationExample2 extends BaseClass {
	
	@Test
	public void test3() {
		System.out.println("Inside test case3");

}
	
	@Test(groups= {"sanity"})
	public void test4() {
		System.out.println("Inside test case4");
}
}