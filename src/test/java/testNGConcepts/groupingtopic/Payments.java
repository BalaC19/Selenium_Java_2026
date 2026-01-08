package testNGConcepts.groupingtopic;

import org.testng.annotations.Test;

public class Payments {
	@Test(priority = 1, groups = { "sanity", "Regression" })
	void payementbank() {
		System.out.println("logged in facebook");

	}

	@Test(priority = 2, groups = { "Sanity", "Regression" })
	void payementbank1() {
		System.out.println("logged in twitter");

	}

	@Test(priority = 3, groups = { "Sanity", "Regression" })
	void payementbank3() {
		System.out.println("insta");
	}

}
