package SeleniumMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowHandlesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.linkedin.com/");
		driver.manage().window().maximize();
		//explicit wait
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10)); 
		
		mywait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(" ")));
		
		String parentid = driver.getWindowHandle();
		System.out.println(parentid);
		
	}	

}
