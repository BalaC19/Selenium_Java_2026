package testNGConcepts;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
	@Test(priority = 1)
	void openapp() {

		AssertJUnit.assertTrue(true);
	}

	@Test(priority = 2, dependsOnMethods = { "openapp" })
	void login() {
		AssertJUnit.assertTrue(true);
	}

	@Test(priority = 3, dependsOnMethods = { "login", "openapp" })
	void search() {
		AssertJUnit.assertTrue(false);

	}

	@Test(priority = 4, dependsOnMethods = { "search" })
	void advancedsearch() {
		AssertJUnit.assertTrue(true);
	}

	@Test(priority = 5, dependsOnMethods = { "login" })
	void logout() {
		AssertJUnit.assertTrue(true);
	}

}
