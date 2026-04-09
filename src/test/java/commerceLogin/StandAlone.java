package commerceLogin;

import java.time.Duration;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StandAlone {

	public static void main(String[] args) throws InterruptedException {

		String productname = "ZARA COAT 3";
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().window().maximize();
		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("userEmail")).sendKeys("bala123@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Bala@12345");
		driver.findElement(By.id("login")).click();

		// explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		WebElement prod = products.stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst()
				.orElse(null);
		prod.findElement(By.cssSelector("[class='btn w-10 rounded']")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));

		// wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();

		List<WebElement> cartProducts = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		Boolean match = cartProducts.stream()
				.anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productname));
		Assert.assertTrue(match);

		// scroll to checkout
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement checkout = driver.findElement(By.xpath("//button[text()='Checkout']"));

		js.executeScript("arguments[0].scrollIntoView()", checkout);
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
		checkout.click();

		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("123");

		WebElement PlaceOrder = driver.findElement(By.xpath("//a[text()='Place Order ']"));

		js.executeScript("arguments[0].scrollIntoView()", PlaceOrder);

		// auto suggestive drop down

		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");

		List<WebElement> options = driver.findElements(By.xpath("//button[@type='button']"));

		for (WebElement op : options) {
			if (op.getText().equals("India")) {
				op.click();
				break;
			}

		}

		PlaceOrder.click();

		String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		Thread.sleep(1500);
		driver.close();

	}

}
