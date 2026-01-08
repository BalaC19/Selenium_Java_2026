package strtjava;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.

public class SeleniumWaits {

	public static void main(String[] args) {
		

		ChromeDriver driver = new ChromeDriver();
		
		driver.get("http://demo.nopcommerce.com/");
		driver.manage().window().maximize();
	
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
// one statement, used single time, easy to use , applicable for all elements, it will not wait maximun time if element is available.
		
		// explicit wait 
		// first new to object 
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10)); 
		
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
		
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// explicit wait
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));
		
	}

}
