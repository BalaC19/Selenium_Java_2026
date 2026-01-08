package testNGConcepts;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/* 1.login ---@BeforeMethod
 * 2.search---@Test
 * 3.logout---@AfterMethod
 *4.login---
 *5.advanced login
 *6.logout */
 
public class AnnotationsDemo1 {
	@BeforeMethod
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
	
	@AfterMethod
	void Logout() {
		System.out.println("signed out");
	}

}
