package SeleniumScenariosPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BootTrapdropdown {

	public static void main(String[] args) {
		

	//	WebDriverManager.chromedriver().browserVersion("138.0").setup();

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//open url
		driver.get("https://www.hdfcbank.com/");
		
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// get page title 
		String pagetitle = driver.getTitle();
		System.out.println(pagetitle);
		
		// to select producttype dropdown
		driver.findElement(By.xpath("//div[@class='sBtn-text']")).click();
	
		//driver.findElement(By.xpath("//div[@class ='drp1']//div[@class ='dropdown']")).click();
		List<WebElement> ProductType = driver.findElements(By.xpath("//ul[@class='options']//li"));
		selectdropdownvalues(ProductType,"Accounts");
		
		
    		// to select product dropdown 
		driver.findElement(By.xpath("(//div[@class='sBtn-text'])[2]")).click();
		
		List<WebElement> Product = driver.findElements(By.xpath("//ul[@class='options']//li"));
		
		selectdropdownvalues(Product,"Savings Accounts");
		
	//	driver.close();
		
	}

	 public static void selectdropdownvalues(List<WebElement>  options , String value)
	 {
		 
		 for (WebElement option: options) 
		 {
			 if (option.getText().equals(value))
			 {
				 option.click();
				 break;
			 }
			 
		 }
		 
		
	}
}
