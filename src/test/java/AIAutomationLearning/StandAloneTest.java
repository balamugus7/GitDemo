package AIAutomationLearning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {
	
	public static void main(String[] args) throws InterruptedException {
	
	String productName = "ZARA COAT 3";
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://rahulshettyacademy.com/client");
	driver.findElement(By.id("userEmail")).sendKeys("balamugus3@gmail.com");
	driver.findElement(By.id("userPassword")).sendKeys("Nice4you");
	driver.findElement(By.id("login")).click();
	
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
	
	List <WebElement> Products = driver.findElements(By.cssSelector(".mb-3"));	
	WebElement product = Products.stream().filter(Product->Product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")).findFirst().orElse(null);
	product.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	

	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
	
	
	try {
		Thread.sleep(3);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	driver.manage().window().maximize();

	driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
	
	List <WebElement> products = driver.findElements(By.cssSelector(".cartSection h3"));	
	
	Boolean match = products.stream().anyMatch(product1 -> product1.getText().equalsIgnoreCase(productName));
	Assert.assertTrue(match);
	
	driver.findElement(By.cssSelector(".totalRow button")).click();
	
	Actions a = new Actions(driver);
	a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "India").build().perform();
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	Thread.sleep(3);
	driver.findElement(By.xpath("//button[@type='button'])[2]")).click();
	
	//(//button[@type='button'])[2]
	driver.findElement(By.cssSelector(".action__submit")).click();
	
	
}
}
