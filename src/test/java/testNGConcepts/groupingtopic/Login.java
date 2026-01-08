package testNGConcepts.groupingtopic;

import org.testng.annotations.Test;

public class Login {

	@Test(priority = 1, groups = { "Sanity" })
	void loginfacebook() {
		System.out.println("logged in facebook");

	}

	@Test(priority = 2, groups = { "Sanity" })
	void logintwitter() {
		System.out.println("logged in twitter");

	}

	@Test(priority = 3, groups = { "Sanity" })
	void logininsta() {
		System.out.println("insta");
	}
}
