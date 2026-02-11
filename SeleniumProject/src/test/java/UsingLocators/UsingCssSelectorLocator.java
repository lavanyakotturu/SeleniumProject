package UsingLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelectorLocator {
	public static void main(String[] args) throws InterruptedException {
		//lanuch the bwrowser
		WebDriver driver=new ChromeDriver();
		
		//maximize the window
		driver.manage().window().maximize();
		
		//navigate to an application
		driver.get("https://www.facebook.com/");
		
		//identify the usnm tf and send text
		driver.findElement(By.cssSelector("input[data-testid='royal-email']")).sendKeys("Selenium");
		
		//identify the pwdnm tf and send text
		driver.findElement(By.cssSelector("input[data-testid='royal-pass']")).sendKeys("abc123");

		//identify login button and click on it
		driver.findElement(By.cssSelector("button[name='login']")).click();
		
		Thread.sleep(2000);
		
		driver.quit();
	}
}
