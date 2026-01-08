package SeleniumMethods;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();

		// open url
		driver.get("https://demo.nopcommerce.com/login?returnUrl=%2F");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//ul[@class='top-menu notmobile']//a[normalize-space()='Computers']")).click();
		
		TakesScreenshot screenshot = (TakesScreenshot) driver;

		File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

		FileUtils.copyFile(srcFile, new File(System.getProperty(".Screenshot/screenshot.jpeg")));

		//driver.quit();

	}

}
