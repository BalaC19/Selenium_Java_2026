package testNGConcepts.groupingtopic;

import org.testng.annotations.Test;

public class Signup {

	@Test(priority = 1, groups = { "Regression" })
	void Signupmail() {
		System.out.println("logged in facebook");

	}

	@Test(groups = { "Regression" })
	void Signupoutlook() {
		System.out.println("logged in twitter");

	}

	@Test(groups = { "Regression" })
	void Signgmail() {
		System.out.println("insta");
	}

}
