package SeleniumMethods.actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	
	WebDriver driver = new ChromeDriver();
	Actions action = new Actions(driver);
	
	public void right(){
		
		driver.manage().window().maximize();
		driver.get("");
	
	WebElement search = driver.findElement(By.xpath(""));
	
	
	
	action.contextClick(search).build().perform();
	}
	
	public void hover() {
		
		driver.get("https://demo.automationtesting.in/Register.html");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement switchto = driver.findElement(By.xpath("//a[normalize-space()='SwitchTo']"));
		action.moveToElement(switchto).build().perform();
	}
	
	public static void main(String[] args) {
		
		RightClick hover = new RightClick();
		hover.hover();
		
		
		
	}
	

}
