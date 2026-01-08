package testNGConcepts;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTestcase {

	@Test(priority = 1)
	void launchurl() {
		WebDriver driver = new ChromeDriver();
		driver.get("");
		System.out.println("URL");
	}

	@Test(priority = 2)
	void applogin() {
		System.out.println("login to application");
	}

	@Test(priority = 2)
	void endlogout() {
		System.out.println("logout application");
	}
}
