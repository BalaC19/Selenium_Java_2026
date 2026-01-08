package SeleniumMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.worldometers.info/geography/flags-of-the-world/");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
	//	js.executeScript("window.scrollBy(0,3000)");
		
	//	js.executeScript("document.body.style.zoom = '50%'");
		
		WebElement element = driver.findElement(By.xpath("//span[normalize-space()='India']"));
		
		// scrolls page till element found
		js.executeScript("arguments[0].scrollIntoView()",element);
		
		//to scroll page selenium will not have feature, so create a javascript executor with upcasting
		
	}

}
