package SeleniumMethods;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownanotherexample {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		// Scroll page to visible element
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.id("country"));
	//	js.executeScript("arguments[0].scrollintoView()", element); // failed 
		js.executeScript("arguments[0].scrollIntoView(true);", element);  // passed 
		// select dropdown
		
		// single dropdown selection
		WebElement countrydropdown = driver.findElement(By.id("country"));
		Select Countrydd = new Select(countrydropdown);
		Countrydd.selectByValue("france");
	//	Countrydd.deselectAll();
		
		// to count all elements 
		List<WebElement> countrydropdown1 = Countrydd.getOptions();
		
	//	System.out.println(countrydropdown1.size());
		
	/*	for (int i=0; i<countrydropdown1.size();i++) {
			
			System.out.println(countrydropdown1.get(i).getText());
		}
		*/
		for (WebElement op:countrydropdown1) {
			
			System.out.println(op.getText());
			
		}

		driver.quit();

	}

}
