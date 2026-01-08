package SeleniumMethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().window().maximize();
		// implicit wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement countrynameEle = driver.findElement(By.xpath("//select[@id =\"country-list\"]"));
		Select countryname = new Select (countrynameEle);
		
		
		countryname.selectByIndex(2);
		countryname.selectByValue("1");
		countryname.selectByVisibleText("France");
		List<WebElement> options =countryname.getOptions();
		System.out.println(options.size());
		
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}	
		
		driver.quit();
	}
	

}
