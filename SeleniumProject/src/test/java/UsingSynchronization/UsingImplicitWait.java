package UsingSynchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UsingImplicitWait {
	@Test
	public void demo() throws InterruptedException {
		//launch the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an appln
		driver.get("https://www.shoppersstack.com/");
		
		//Thread.sleep(10000);
		
		//identify login btn and click on it
		driver.findElement(By.id("loginBtn")).click();
		
		Thread.sleep(3000);
		
		//close the browser
		driver.quit();
	}
}
