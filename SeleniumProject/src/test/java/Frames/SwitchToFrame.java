package Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SwitchToFrame {
	@Test
	public void SwitchUsingIndexing() throws InterruptedException {
		//launch  the browser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//navigate to an apln
		driver.get("https://www.zomato.com/india");
		Thread.sleep(3000);
		
		//identify login link and click on it
		driver.findElement(By.linkText("Log in")).click();
		Thread.sleep(3000);

		
		//switch the driver control to frame 
		//driver.switchTo().frame("auth-login-ui");
//		WebElement loginframe=driver.findElement(By.xpath("//iframe[@id='auth-login-ui']"));
//		driver.switchTo().frame(loginframe);
		driver.switchTo().frame(2);
		Thread.sleep(3000);

		//identify mbn tf and pass the text
		driver.findElement(By.xpath("//input[@type='number']")).sendKeys("9876543210");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//i[@aria-label='close Modal']")).click();
		
		//switch back to the main webpage
		driver.switchTo().defaultContent();
		Thread.sleep(3000);

		//click on add restaurant
		driver.findElement(By.linkText("Add restaurant")).click();
		Thread.sleep(3000);
		
		
		//close the browser
		driver.quit();
		
		
	}
}
