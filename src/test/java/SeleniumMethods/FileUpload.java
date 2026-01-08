package SeleniumMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		// single upload
/*		driver.findElement(By.name("filesToUpload")).sendKeys("C:\\Users\\bchandup\\Downloads\\Info.txt");
		
	if (driver.findElement(By.xpath("//ul[@id=\"fileList\"]//li")).getText().equals("Info.txt"))
		{
		System.out.println("File is uploaded sucessfully");
		}
	else
	{
		System.out.println("File upload failed");
	}
	*/
	// multiple files upload
	
	String file1 = "C:\\Users\\bchandup\\Downloads\\Info.txt";
	String file2 = "C:\\Users\\bchandup\\Downloads\\Day10.txt";
	driver.findElement(By.name("filesToUpload")).sendKeys(file1+"\n"+ file2);
	
	int nooffiles = driver.findElements(By.xpath("//ul[@id=\"fileList\"]//li")).size();
	
	if(nooffiles==2)
	{
		System.out.println("All Files are uploaded");
		
	}
	else
	{
		System.out.println("incorrect files are uploaded");
	}
	
 }

}
