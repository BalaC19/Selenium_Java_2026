package SeleniumMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Enterkeys {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//right click on web element
		
		WebElement rightclick = driver.findElement(By.name("username"));
		
		Actions actions = new Actions(driver);
		 
		actions.contextClick(rightclick).build().perform(); // right click 
		
		//scroll page down, java script executor
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		
		jse.executeScript("window.scrollBy(0,200)");
		
		driver.findElement(By.xpath("//button[@type='submit']")).sendKeys(Keys.ENTER);

		
	}

}
