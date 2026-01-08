package SeleniumMethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		// implicit wait
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//	WebElement countrynameEle = driver.findElement(By.xpath("//select[@id =\"country-list\"]"));
		
	//	List <WebElement> frames =driver.findElements(By.xpath("//iframe | //frames"));
	//	System.out.println(frames.size());
	System.out.println(driver.findElements(By.tagName("frame")).size());
		
	
	
		

	}

}
