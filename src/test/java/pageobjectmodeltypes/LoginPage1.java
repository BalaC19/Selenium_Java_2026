package pageobjectmodeltypes;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 {
	
	// with Page Factory 
	WebDriver driver;
	
	LoginPage1(WebDriver driver){
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	
	}
	
	@FindBy (id = " ")
	WebElement usernamefield; // web element name

}
