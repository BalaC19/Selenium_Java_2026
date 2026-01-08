package SeleniumMethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://selectorshub.com/xpath-practice-page/");
		// to get page title
		String pageTitle =driver.getTitle();
		System.out.println(pageTitle);
		
		List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		
		System.out.println(frames);
		
		driver.findElement(By.id("shub11")).sendKeys("rohithsonu253@gmail.com");  // enter email 
		driver.findElement(By.name("email")).sendKeys("Rohith@12345");
		driver.findElement(By.className("form-control")).sendKeys("Dell");
		
		
		
		
		
		
		

	}

}
