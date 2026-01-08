package strtjava;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();
		
		driver.get("");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(driver.findElement(By.className("")).getText());
		Alert alert = driver.switchTo().alert();
		String alertMessage = alert.getText();
		 
		 if (alertMessage.contains("ok"))
		 {
			 System.out.println("ok" + alertMessage);
			 alert.accept();
		 }
		 else if (alertMessage.contains("cancel"))
		 {
			 System.out.println("cancel"+ alertMessage);
			 alert.dismiss();
		 }
		 
		// alert predefinded methods
		alert.sendKeys("Accept");
		alert.getText();
		
		
		
		
		int arr[] = {12,32,34,345,23};
		
		for (int i=0; i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
		
		
		for(int val: arr) {
			System.out.println(val+" ");
		}
		
		}	
		 
		
		 
		 
		 
		
	}


