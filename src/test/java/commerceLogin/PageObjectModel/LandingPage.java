package commerceLogin.PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commerceLogin.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;

	
	// constructor
	public LandingPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	// locators
	@FindBy(id = "userEmail")
	WebElement userEmail;
	@FindBy(id = "userPassword")
	WebElement pwd;
	@FindBy(id = "login")
	WebElement submit;

	// action methods

	public void LoginApplication(String email, String password) {

		userEmail.sendKeys(email);
		pwd.sendKeys(password);
		submit.click();
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

}
