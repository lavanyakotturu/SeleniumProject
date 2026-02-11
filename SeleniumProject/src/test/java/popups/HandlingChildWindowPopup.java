package popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import GenericUtilities.WebDriverUtilities;

public class HandlingChildWindowPopup {
	@Test
	public void HandlingMultipleWindows() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.flipkart.com/");
		
		//identify search tf and pass the text
		driver.findElement(By.name("q")).sendKeys("mobile"+Keys.ENTER);
		Thread.sleep(2000);
		
		//identify product name and click on it
		driver.findElement(By.xpath("//div[contains(text(),'Silver,')]")).click();
		Thread.sleep(3000);
		
		//fetch the parent window id
		String pwid = driver.getWindowHandle();
		
		//fetch all the window ids
		Set<String> wids = driver.getWindowHandles();
		
		for(String s:wids) {
			driver.switchTo().window(s);
			Thread.sleep(3000);
			if(driver.getTitle().contains("realme P4x 5G (256 GB Storage, 8 GB RAM)")) {
				
				WebElement addToCart = driver.findElement(By.xpath("//button[text()='Add to cart']"));
				JavascriptExecutor js=(JavascriptExecutor)driver;
				
				js.executeScript("arguments[0].scrollIntoView(true)",addToCart);
				addToCart.click();
				Thread.sleep(3000);
			}
		}
		
		//switch back to the parent window id
		driver.switchTo().window(pwid);
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}
}
