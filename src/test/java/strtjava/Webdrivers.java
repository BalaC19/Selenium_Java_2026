package strtjava;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdrivers {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		// isDisplayed
		
		WebElement logo =	driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		System.out.println("Display status of Logo:"+logo.isDisplayed());
		
		// to click on login hyperlink
/**	
		driver.findElement(By.className("ico-register")).click();
		
		
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.name("FirstName")).sendKeys("Ram");
		driver.findElement(By.name("LastName")).sendKeys("Krishna");
		driver.findElement(By.id("Email")).sendKeys("rohtihsonu523@gmail.com");
		driver.findElement(By.xpath("//input[@data-val-regex-pattern=\"^.{6,64}$\"]")).sendKeys("Krishna@123");
		driver.findElement(By.xpath("//input[@data-val-equalto=\"The password and confirmation password do not match.\"]")).sendKeys("Krishna@123");
		
		driver.findElement(By.name("register-button")).click();
		
		**/
		
		//Login to page
		
		
		driver.findElement(By.xpath("//a[@href=\"/login?returnUrl=%2F\"]")).click();
		driver.findElement(By.xpath("//input[@class=\'email\']")).sendKeys("rohtihsonu523@gmail.com");
		driver.findElement(By.xpath("//input[@name=\'Password\']")).sendKeys("Krishna@123");
		driver.findElement(By.xpath("//button[@class=\"button-1 login-button\"]")).click();

		
	}

}
