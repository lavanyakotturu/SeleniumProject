package popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ShopperStack {
	@Test
	public void Handling_multipleWindows() throws InterruptedException {
		// launch the browser
		WebDriver driver = new ChromeDriver();

		// maximize the window
		driver.manage().window().maximize();

		// implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		// naviagte to application
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(2000);
		String pwid = driver.getWindowHandle();
		
		//identify kids  link and click on it
		driver.findElement(By.id("kids")).click();
		Thread.sleep(2000);
		
		//identify one product and click on it
		 WebElement prod = driver.findElement(By.xpath("//img[contains(@alt,'Boys')]"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", prod);
		Thread.sleep(2000);
		
		//idnetify compare button and click on it
		driver.findElement(By.id("compare")).click();
		Thread.sleep(2000);
		
		
		//identify all window ids
//		Set<String> wids = driver.getWindowHandles();
//		for(String s:wids) {
//			driver.switchTo().window(s);
//			Thread.sleep(2000);
//			if(driver.getTitle().contains("ShoppersStack | Product Description")) {
//				driver.findElement(By.id("compare")).click();
//				Thread.sleep(2000);
//			}
//		}
		//driver.quit();
	}
}
