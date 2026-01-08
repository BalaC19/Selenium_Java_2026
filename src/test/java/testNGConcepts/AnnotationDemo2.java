package testNGConcepts;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo2 {

	@BeforeClass
	void login() {
		System.out.println("logged in to application");
	}
	@Test(priority = 1)
	void Search() {
		System.out.println("searched");
	}
	@Test(priority =2)
	void AdvancedSerach() {
		System.out.println("advanced search item");
	}
	
	@AfterClass
	void Logout() {
		System.out.println("signed out");
	}

}
