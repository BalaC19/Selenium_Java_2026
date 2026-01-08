package SeleniumScenariosPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorldPopulationData {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.worldometers.info/world-population/");
		driver.manage().window().maximize();
		// Implicit wait 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement population = driver.findElement(By.className("flex flex-col items-center gap-2 md:gap-4 mt-5 mb-8"));
		System.out.println(population.getText());
		
		driver.quit();
	}

}
